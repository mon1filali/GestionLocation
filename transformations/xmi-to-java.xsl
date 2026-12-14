<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="2.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform"
    xmlns:xmi="http://schema.omg.org/spec/XMI/2.1"
    xmlns:uml="http://www.eclipse.org/uml2/2.0.0/UML"
    xmlns:xs="http://www.w3.org/2001/XMLSchema"
    xmlns:f="urn:java"
    exclude-result-prefixes="xmi uml xs">

    <xsl:output method="text" encoding="UTF-8"/>
    <!-- Saxon resolves these paths relative to transformations/generate-java.xsl -->
    <xsl:param name="outputRoot" select="''"/>

    <xsl:key name="element-by-id" match="*[@xmi:id]" use="@xmi:id"/>

    <xsl:function name="f:java-type" xmlns:f="urn:java">
        <xsl:param name="id"/>
        <xsl:param name="context"/>
        <xsl:choose>
            <xsl:when test="$id = 'string_id'">String</xsl:when>
            <xsl:when test="$id = 'int_id'">int</xsl:when>
            <xsl:when test="$id = 'double_id'">double</xsl:when>
            <xsl:when test="$id = 'boolean_id'">boolean</xsl:when>
            <xsl:when test="$id = 'Date_id'">java.time.LocalDate</xsl:when>
            <xsl:when test="$id = 'void_id'">void</xsl:when>
            <xsl:when test="$id = 'List_id'">java.util.List</xsl:when>
            <xsl:otherwise>
                <xsl:variable name="element" select="key('element-by-id', string($id), root($context))[1]"/>
                <xsl:choose>
                    <xsl:when test="$element/@xmi:type = 'uml:Enumeration' or $element/@xmi:type = 'uml:Class'">
                        <xsl:value-of select="$element/@name"/>
                    </xsl:when>
                    <xsl:otherwise>Object</xsl:otherwise>
                </xsl:choose>
            </xsl:otherwise>
        </xsl:choose>
    </xsl:function>

    <xsl:function name="f:lower-first" xmlns:f="urn:java">
        <xsl:param name="s"/>
        <xsl:sequence select="concat(lower-case(substring(string($s),1,1)), substring(string($s),2))"/>
    </xsl:function>

    <xsl:template match="/">
        <xsl:variable name="model" select="/xmi:XMI/uml:Model"/>
        <xsl:variable name="classes" select="$model/packagedElement[@xmi:type='uml:Class']"/>
        <xsl:variable name="enums" select="$model/packagedElement[@xmi:type='uml:Enumeration']"/>

        <!-- UML enumerations -->
        <xsl:for-each select="$enums">
            <xsl:variable name="name" select="@name"/>
            <xsl:result-document href="{concat($outputRoot,'enumeration/',$name,'.java')}" method="text" encoding="UTF-8">
                <xsl:text>package enumeration;&#10;&#10;public enum </xsl:text><xsl:value-of select="$name"/><xsl:text> {&#10;</xsl:text>
                <xsl:for-each select="packagedElement/*[local-name()='Extension']/*[local-name()='vpumlChildModels']/*[local-name()='vpumlModel']/*[local-name()='properties']/*[local-name()='property'][@name='name']/@value">
                    <xsl:text>    </xsl:text><xsl:value-of select="upper-case(.)"/>
                    <xsl:if test="position() != last()"><xsl:text>,</xsl:text></xsl:if>
                    <xsl:text>&#10;</xsl:text>
                </xsl:for-each>
                <xsl:text>}&#10;</xsl:text>
            </xsl:result-document>
        </xsl:for-each>

        <!-- UML classes: domain classes, views and controllers ( i respect MVC Architecture) -->
        <xsl:for-each select="$classes">
            <xsl:variable name="class" select="."/>
            <xsl:variable name="name" select="@name"/>
            <xsl:variable name="id" select="@xmi:id"/>
            <xsl:variable name="isController" select="ends-with($name,'Controller')"/>
            <xsl:variable name="isView" select="starts-with($name,'IHM')"/>
            <xsl:variable name="folder" select="if ($isController) then 'controller/' else if ($isView) then 'view/' else 'model/'"/>
            <xsl:variable name="package" select="if ($isController) then 'controller' else if ($isView) then 'view' else 'model'"/>
            <xsl:variable name="parentId" select="generalization/@general"/>
            <xsl:variable name="parent" select="key('element-by-id',string($parentId),root($class))[1]"/>

            <xsl:result-document href="{concat($outputRoot,$folder,$name,'.java')}" method="text" encoding="UTF-8">
                <xsl:text>package </xsl:text><xsl:value-of select="$package"/><xsl:text>;&#10;&#10;</xsl:text>
                <xsl:text>import enumeration.*;&#10;</xsl:text>
                <xsl:if test="$package != 'model'"><xsl:text>import model.*;&#10;</xsl:text></xsl:if>
                <xsl:text>import java.time.LocalDate;&#10;&#10;</xsl:text>
                <xsl:text>public class </xsl:text><xsl:value-of select="$name"/>
                <xsl:if test="$parent">
                    <xsl:text> extends </xsl:text><xsl:value-of select="$parent/@name"/>
                </xsl:if>
                <xsl:text> {&#10;</xsl:text>

                <!-- OCL constraints stored as Visual Paradigm Notes -->
                <xsl:for-each select="root($class)//*[@annotatedElement = $id and @xmi:type = 'uml:Comment' and starts-with(@name, 'OCL -')]">
                    <xsl:text>&#10;    /**&#10;</xsl:text>
                    <xsl:text>     * Contrainte OCL : </xsl:text>
                    <xsl:value-of select="substring-after(@name, 'OCL - ')"/>
                    <xsl:text>&#10;     * Expression :&#10;     * </xsl:text>
                    <xsl:value-of select="replace(string(@body), '\r?\n', '&#10;     * ')"/>
                    <xsl:text>&#10;     */&#10;</xsl:text>
                </xsl:for-each>



                <!-- Attributes declared directly in this class -->
                <xsl:for-each select="ownedAttribute[not(@association)]">
                    <xsl:text>    private </xsl:text>
                    <xsl:value-of select="f:java-type(@type, .)"/>
                    <xsl:text> </xsl:text><xsl:value-of select="@name"/><xsl:text>;&#10;</xsl:text>
                </xsl:for-each>

                
                <!-- Association attributes with multiplicity management -->
                <xsl:for-each select="$model/packagedElement[@xmi:type='uml:Association']/ownedEnd[@type=$id]">

                    <xsl:variable name="otherEnd" select="../ownedEnd[not(@type=$id)][1]"/>
                    <xsl:variable name="otherId" select="$otherEnd/@type"/>
                    <xsl:variable name="other" select="key('element-by-id', string($otherId), root($class))[1]"/>

                    <xsl:variable name="upper" select="string(($otherEnd/upperValue/@value, '1')[1])"/>
                    <xsl:variable name="isMany" select="$upper = '*' or (number($upper) gt 1)"/>

                    <xsl:variable name="fieldName"
                        select="if ($otherEnd/@name != '')
                                then string($otherEnd/@name)
                                else if ($isMany)
                                then concat(f:lower-first($other/@name), 's')
                                else f:lower-first($other/@name)"/>

                    <xsl:if test="$other/@xmi:type='uml:Class'">
                        <xsl:text>    private </xsl:text>

                        <xsl:choose>
                            <xsl:when test="$isMany">
                                <xsl:text>java.util.List&lt;</xsl:text>
                                <xsl:value-of select="$other/@name"/>
                                <xsl:text>&gt; </xsl:text>
                                <xsl:value-of select="$fieldName"/>
                                <xsl:text> = new java.util.ArrayList&lt;&gt;();&#10;</xsl:text>
                            </xsl:when>
                            <xsl:otherwise>
                                <xsl:value-of select="$other/@name"/>
                                <xsl:text> </xsl:text>
                                <xsl:value-of select="$fieldName"/>
                                <xsl:text>;&#10;</xsl:text>
                            </xsl:otherwise>
                        </xsl:choose>
                    </xsl:if>
                </xsl:for-each>


                <xsl:text>&#10;    public </xsl:text><xsl:value-of select="$name"/><xsl:text>() { }&#10;&#10;</xsl:text>

                <!-- Getters and setters for attributes -->
                <xsl:for-each select="ownedAttribute[not(@association)]">
                    <xsl:variable name="attrName" select="@name"/>
                    <xsl:variable name="type" select="f:java-type(@type, .)"/>
                    <xsl:variable name="cap" select="concat(upper-case(substring($attrName,1,1)),substring($attrName,2))"/>
                    <xsl:text>    public </xsl:text><xsl:value-of select="$type"/><xsl:text> get</xsl:text><xsl:value-of select="$cap"/><xsl:text>() { return </xsl:text><xsl:value-of select="$attrName"/><xsl:text>; }&#10;</xsl:text>
                    <xsl:text>    public void set</xsl:text><xsl:value-of select="$cap"/><xsl:text>(</xsl:text><xsl:value-of select="$type"/><xsl:text> </xsl:text><xsl:value-of select="$attrName"/><xsl:text>) { this.</xsl:text><xsl:value-of select="$attrName"/><xsl:text> = </xsl:text><xsl:value-of select="$attrName"/><xsl:text>; }&#10;&#10;</xsl:text>
                </xsl:for-each>

               
                <!-- Accessors for association references with multiplicity management -->
                <xsl:for-each select="$model/packagedElement[@xmi:type='uml:Association']/ownedEnd[@type=$id]">

                    <xsl:variable name="otherEnd" select="../ownedEnd[not(@type=$id)][1]"/>
                    <xsl:variable name="otherId" select="$otherEnd/@type"/>
                    <xsl:variable name="other" select="key('element-by-id', string($otherId), root($class))[1]"/>

                    <xsl:variable name="upper" select="string(($otherEnd/upperValue/@value, '1')[1])"/>
                    <xsl:variable name="isMany" select="$upper = '*' or (number($upper) gt 1)"/>

                    <xsl:variable name="fieldName"
                        select="if ($otherEnd/@name != '')
                                then string($otherEnd/@name)
                                else if ($isMany)
                                then concat(f:lower-first($other/@name), 's')
                                else f:lower-first($other/@name)"/>

                    <xsl:if test="$other/@xmi:type='uml:Class'">

                        <xsl:variable name="cap"
                            select="concat(upper-case(substring($fieldName,1,1)),substring($fieldName,2))"/>

                        <xsl:choose>
                            <xsl:when test="$isMany">
                                <xsl:text>    public java.util.List&lt;</xsl:text>
                                <xsl:value-of select="$other/@name"/>
                                <xsl:text>&gt; get</xsl:text>
                                <xsl:value-of select="$cap"/>
                                <xsl:text>() { return </xsl:text>
                                <xsl:value-of select="$fieldName"/>
                                <xsl:text>; }&#10;</xsl:text>

                                <xsl:text>    public void set</xsl:text>
                                <xsl:value-of select="$cap"/>
                                <xsl:text>(java.util.List&lt;</xsl:text>
                                <xsl:value-of select="$other/@name"/>
                                <xsl:text>&gt; </xsl:text>
                                <xsl:value-of select="$fieldName"/>
                                <xsl:text>) { this.</xsl:text>
                                <xsl:value-of select="$fieldName"/>
                                <xsl:text> = </xsl:text>
                                <xsl:value-of select="$fieldName"/>
                                <xsl:text>; }&#10;&#10;</xsl:text>
                            </xsl:when>

                            <xsl:otherwise>
                                <xsl:text>    public </xsl:text>
                                <xsl:value-of select="$other/@name"/>
                                <xsl:text> get</xsl:text>
                                <xsl:value-of select="$cap"/>
                                <xsl:text>() { return </xsl:text>
                                <xsl:value-of select="$fieldName"/>
                                <xsl:text>; }&#10;</xsl:text>

                                <xsl:text>    public void set</xsl:text>
                                <xsl:value-of select="$cap"/>
                                <xsl:text>(</xsl:text>
                                <xsl:value-of select="$other/@name"/>
                                <xsl:text> </xsl:text>
                                <xsl:value-of select="$fieldName"/>
                                <xsl:text>) { this.</xsl:text>
                                <xsl:value-of select="$fieldName"/>
                                <xsl:text> = </xsl:text>
                                <xsl:value-of select="$fieldName"/>
                                <xsl:text>; }&#10;&#10;</xsl:text>
                            </xsl:otherwise>
                        </xsl:choose>

                    </xsl:if>
                </xsl:for-each>


                <!-- Operations and parameter signatures -->
               
                <xsl:for-each select="ownedOperation">
                    <xsl:variable name="returnParam" select="ownedParameter[@direction='return'][1]"/>
                  
                    <xsl:variable name="returnTypeId" select="string($returnParam/@type)"/>

                    <xsl:variable name="genericType"
                        select="string($returnParam/*[local-name()='Extension']/*[local-name()='genericType']/@*[local-name()='value'])"/>

                    <xsl:variable name="returnType">
                        <xsl:choose>
                            <xsl:when test="$returnTypeId = 'List_id' and starts-with($genericType, 'List&lt;')">
                                <xsl:value-of select="concat(
                                    'java.util.List&lt;',
                                    substring-before(substring-after($genericType, '&lt;'), '&gt;'),
                                    '&gt;'
                                )"/>
                            </xsl:when>
                            <xsl:when test="$returnTypeId = 'List_id'">
                                <xsl:text>java.util.List</xsl:text>
                            </xsl:when>
                            <xsl:otherwise>
                                <xsl:value-of select="if ($returnParam)
                                    then f:java-type($returnParam/@type, $returnParam)
                                    else 'void'"/>
                            </xsl:otherwise>
                        </xsl:choose>
                    </xsl:variable>


                    <xsl:text>    public </xsl:text>
                    <xsl:value-of select="$returnType"/>
                    <xsl:text> </xsl:text>
                    <xsl:value-of select="@name"/>
                    <xsl:text>(</xsl:text>

                    <xsl:for-each select="ownedParameter[not(@direction='return')]">
                        <xsl:if test="position() gt 1"><xsl:text>, </xsl:text></xsl:if>
                        <xsl:value-of select="f:java-type(@type, .)"/>
                        <xsl:text> </xsl:text>
                        <xsl:value-of select="if (@name) then @name else concat('arg',position())"/>
                    </xsl:for-each>

                    <xsl:text>) {&#10;</xsl:text>

                    <xsl:choose>
                        <xsl:when test="$returnType = 'void'">
                            <xsl:text>    }&#10;&#10;</xsl:text>
                        </xsl:when>
                        <xsl:when test="$returnType = 'boolean'">
                            <xsl:text>        return false;&#10;    }&#10;&#10;</xsl:text>
                        </xsl:when>
                        <xsl:when test="$returnType = 'int'">
                            <xsl:text>        return 0;&#10;    }&#10;&#10;</xsl:text>
                        </xsl:when>
                        <xsl:when test="$returnType = 'double'">
                            <xsl:text>        return 0.0;&#10;    }&#10;&#10;</xsl:text>
                        </xsl:when>
                        <xsl:otherwise>
                            <xsl:text>        return null;&#10;    }&#10;&#10;</xsl:text>
                        </xsl:otherwise>
                    </xsl:choose>
                </xsl:for-each>

                <xsl:text>}&#10;</xsl:text>
            </xsl:result-document>
        </xsl:for-each>

            
        <!-- Generation summary -->
        <xsl:result-document href="{concat($outputRoot,'generation-log.txt')}" method="text" encoding="UTF-8">
            <xsl:text>Journal de génération UML vers Java&#10;</xsl:text>
            <xsl:text>Modèle source : Gestion_Location_Vehicules.xmi.uml&#10;</xsl:text>
            
            <xsl:text>Classes Java générées : </xsl:text>
            <xsl:value-of select="count($classes)"/>
            <xsl:text>&#10;</xsl:text>
            
            <xsl:text>Énumérations générées : </xsl:text>
            <xsl:value-of select="count($enums)"/>
            <xsl:text>&#10;</xsl:text>
            
            <xsl:text>Répartition des classes : model=</xsl:text>
            <xsl:value-of select="count($classes[not(starts-with(@name,'IHM')) and not(ends-with(@name,'Controller'))])"/>
            <xsl:text>, view=</xsl:text>
            <xsl:value-of select="count($classes[starts-with(@name,'IHM')])"/>
            <xsl:text>, controller=</xsl:text>
            <xsl:value-of select="count($classes[ends-with(@name,'Controller')])"/>
            <xsl:text>&#10;</xsl:text>
            
            <xsl:text>Contraintes OCL générées : </xsl:text>
            <xsl:value-of select="count(root(.)//*[@xmi:type='uml:Comment' and starts-with(@name,'OCL -')])"/>
            <xsl:text>&#10;</xsl:text>
            
            <xsl:text>Types pris en charge :&#10;</xsl:text>
            <xsl:text>- Types primitifs et chaînes de caractères&#10;</xsl:text>
            <xsl:text>- Dates&#10;</xsl:text>
            <xsl:text>- Classes UML&#10;</xsl:text>
            <xsl:text>- Énumérations UML&#10;</xsl:text>
            <xsl:text>- Collections génériques (List&lt;T&gt;)&#10;</xsl:text>
            
            <xsl:text>Les opérations UML sont générées avec leurs signatures et des corps de méthodes initiaux. La logique métier reste à implémenter.&#10;</xsl:text>
            <xsl:text>Compilation Java : vérifier séparément avec javac.&#10;</xsl:text>
        </xsl:result-document>

        <!-- Main result document is a short report because all Java files are
             written separately with xsl:result-document. -->
        <xsl:text>Transformation terminée. Consultez generated-code/ et generation-log.txt.&#10;</xsl:text>
    </xsl:template>
</xsl:stylesheet>
