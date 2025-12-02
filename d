[1mdiff --git a/nbproject/build-impl.xml b/nbproject/build-impl.xml[m
[1mindex 62d4265..66383cd 100644[m
[1m--- a/nbproject/build-impl.xml[m
[1m+++ b/nbproject/build-impl.xml[m
[36m@@ -119,7 +119,43 @@[m [mis divided into following sections:[m
         <property name="module.name" value=""/>[m
     </target>[m
     <target depends="-pre-init,-init-private,-init-user,-init-project,-init-macrodef-property,-init-modules-supported" name="-do-init">[m
[31m-        <property name="platform.java" value="${java.home}/bin/java"/>[m
[32m+[m[32m        <j2seproject1:property name="platform.home" value="platforms.${platform.active}.home"/>[m
[32m+[m[32m        <j2seproject1:property name="platform.bootcp" value="platforms.${platform.active}.bootclasspath"/>[m
[32m+[m[32m        <j2seproject1:property name="platform.compiler" value="platforms.${platform.active}.compile"/>[m
[32m+[m[32m        <j2seproject1:property name="platform.javac.tmp" value="platforms.${platform.active}.javac"/>[m
[32m+[m[32m        <condition property="platform.javac" value="${platform.home}/bin/javac">[m
[32m+[m[32m            <equals arg1="${platform.javac.tmp}" arg2="$${platforms.${platform.active}.javac}"/>[m
[32m+[m[32m        </condition>[m
[32m+[m[32m        <property name="platform.javac" value="${platform.javac.tmp}"/>[m
[32m+[m[32m        <j2seproject1:property name="platform.java.tmp" value="platforms.${platform.active}.java"/>[m
[32m+[m[32m        <condition property="platform.java" value="${platform.home}/bin/java">[m
[32m+[m[32m            <equals arg1="${platform.java.tmp}" arg2="$${platforms.${platform.active}.java}"/>[m
[32m+[m[32m        </condition>[m
[32m+[m[32m        <property name="platform.java" value="${platform.java.tmp}"/>[m
[32m+[m[32m        <j2seproject1:property name="platform.javadoc.tmp" value="platforms.${platform.active}.javadoc"/>[m
[32m+[m[32m        <condition property="platform.javadoc" value="${platform.home}/bin/javadoc">[m
[32m+[m[32m            <equals arg1="${platform.javadoc.tmp}" arg2="$${platforms.${platform.active}.javadoc}"/>[m
[32m+[m[32m        </condition>[m
[32m+[m[32m        <property name="platform.javadoc" value="${platform.javadoc.tmp}"/>[m
[32m+[m[32m        <condition property="platform.invalid" value="true">[m
[32m+[m[32m            <or>[m
[32m+[m[32m                <contains string="${platform.javac}" substring="$${platforms."/>[m
[32m+[m[32m                <contains string="${platform.java}" substring="$${platforms."/>[m
[32m+[m[32m                <contains string="${platform.javadoc}" substring="$${platforms."/>[m
[32m+[m[32m            </or>[m
[32m+[m[32m        </condition>[m
[32m+[m[32m        <fail unless="platform.home">Must set platform.home</fail>[m
[32m+[m[32m        <fail unless="platform.bootcp">Must set platform.bootcp</fail>[m
[32m+[m[32m        <fail unless="platform.java">Must set platform.java</fail>[m
[32m+[m[32m        <fail unless="platform.javac">Must set platform.javac</fail>[m
[32m+[m[32m        <fail if="platform.invalid">[m
[32m+[m[32m The J2SE Platform is not correctly set up.[m
[32m+[m[32m Your active platform is: ${platform.active}, but the corresponding property "platforms.${platform.active}.home" is not found in the project's properties files.[m[41m [m
[32m+[m[32m Either open the project in the IDE and setup the Platform with the same name or add it manually.[m
[32m+[m[32m For example like this:[m
[32m+[m[32m     ant -Duser.properties.file=&lt;path_to_property_file&gt; jar (where you put the property "platforms.${platform.active}.home" in a .properties file)[m
[32m+[m[32m  or ant -Dplatforms.${platform.active}.home=&lt;path_to_JDK_home&gt; jar (where no properties file is used)[m[41m [m
[32m+[m[32m  </fail>[m
         <available file="${manifest.file}" property="manifest.available"/>[m
         <condition property="splashscreen.available">[m
             <and>[m
[36m@@ -242,20 +278,6 @@[m [mis divided into following sections:[m
         <condition else="" property="javac.profile.cmd.line.arg" value="-profile ${javac.profile}">[m
             <isset property="profile.available"/>[m
         </condition>[m
[31m-        <condition else="false" property="jdkBug6558476">[m
[31m-            <and>[m
[31m-                <matches pattern="1\.[56]" string="${java.specification.version}"/>[m
[31m-                <not>[m
[31m-                    <os family="unix"/>[m
[31m-                </not>[m
[31m-            </and>[m
[31m-        </condition>[m
[31m-        <condition else="false" property="javac.fork">[m
[31m-            <or>[m
[31m-                <istrue value="${jdkBug6558476}"/>[m
[31m-                <istrue value="${javac.external.vm}"/>[m
[31m-            </or>[m
[31m-        </condition>[m
         <property name="jar.index" value="false"/>[m
         <property name="jar.index.metainf" value="${jar.index}"/>[m
         <property name="copylibs.rebase" value="true"/>[m
[36m@@ -343,7 +365,7 @@[m [mis divided into following sections:[m
                         </path>[m
                     </resourcecount>[m
                 </condition>[m
[31m-                <javac debug="@{debug}" deprecation="${javac.deprecation}" destdir="@{destdir}" encoding="${source.encoding}" excludes="@{excludes}" fork="${javac.fork}" includeantruntime="false" includes="@{includes}" source="${javac.source}" sourcepath="@{sourcepath}" srcdir="@{srcdir}" target="${javac.target}" tempdir="${java.io.tmpdir}">[m
[32m+[m[32m                <javac debug="@{debug}" deprecation="${javac.deprecation}" destdir="@{destdir}" encoding="${source.encoding}" excludes="@{excludes}" executable="${platform.javac}" fork="yes" includeantruntime="false" includes="@{includes}" source="${javac.source}" sourcepath="@{sourcepath}" srcdir="@{srcdir}" target="${javac.target}" tempdir="${java.io.tmpdir}">[m
                     <src>[m
                         <dirset dir="@{gensrcdir}" erroronmissingdir="false">[m
                             <include name="*"/>[m
[36m@@ -394,7 +416,7 @@[m [mis divided into following sections:[m
                 <property location="${build.dir}/empty" name="empty.dir"/>[m
                 <mkdir dir="${empty.dir}"/>[m
                 <mkdir dir="@{apgeneratedsrcdir}"/>[m
[31m-                <javac debug="@{debug}" deprecation="${javac.deprecation}" destdir="@{destdir}" encoding="${source.encoding}" excludes="@{excludes}" fork="${javac.fork}" includeantruntime="false" includes="@{includes}" source="${javac.source}" sourcepath="@{sourcepath}" srcdir="@{srcdir}" target="${javac.target}" tempdir="${java.io.tmpdir}">[m
[32m+[m[32m                <javac debug="@{debug}" deprecation="${javac.deprecation}" destdir="@{destdir}" encoding="${source.encoding}" excludes="@{excludes}" executable="${platform.javac}" fork="yes" includeantruntime="false" includes="@{includes}" source="${javac.source}" sourcepath="@{sourcepath}" srcdir="@{srcdir}" target="${javac.target}" tempdir="${java.io.tmpdir}">[m
                     <src>[m
                         <dirset dir="@{gensrcdir}" erroronmissingdir="false">[m
                             <include name="*"/>[m
[36m@@ -436,7 +458,7 @@[m [mis divided into following sections:[m
             <sequential>[m
                 <property location="${build.dir}/empty" name="empty.dir"/>[m
                 <mkdir dir="${empty.dir}"/>[m
[31m-                <javac debug="@{debug}" deprecation="${javac.deprecation}" destdir="@{destdir}" encoding="${source.encoding}" excludes="@{excludes}" fork="${javac.fork}" includeantruntime="false" includes="@{includes}" source="${javac.source}" sourcepath="@{sourcepath}" srcdir="@{srcdir}" target="${javac.target}" tempdir="${java.io.tmpdir}">[m
[32m+[m[32m                <javac debug="@{debug}" deprecation="${javac.deprecation}" destdir="@{destdir}" encoding="${source.encoding}" excludes="@{excludes}" executable="${platform.javac}" fork="yes" includeantruntime="false" includes="@{includes}" source="${javac.source}" sourcepath="@{sourcepath}" srcdir="@{srcdir}" target="${javac.target}" tempdir="${java.io.tmpdir}">[m
                     <src>[m
                         <dirset dir="@{gensrcdir}" erroronmissingdir="false">[m
                             <include name="*"/>[m
[36m@@ -515,7 +537,7 @@[m [mis divided into following sections:[m
             <element name="customizePrototype" optional="true"/>[m
             <sequential>[m
                 <property name="junit.forkmode" value="perTest"/>[m
[31m-                <junit dir="${work.dir}" errorproperty="tests.failed" failureproperty="tests.failed" fork="true" forkmode="${junit.forkmode}" showoutput="true" tempdir="${build.dir}">[m
[32m+[m[32m                <junit dir="${work.dir}" errorproperty="tests.failed" failureproperty="tests.failed" fork="true" forkmode="${junit.forkmode}" jvm="${platform.java}" showoutput="true" tempdir="${build.dir}">[m
                     <syspropertyset>[m
                         <propertyref prefix="test-sys-prop."/>[m
                         <mapper from="test-sys-prop.*" to="*" type="glob"/>[m
[36m@@ -543,7 +565,7 @@[m [mis divided into following sections:[m
             <element name="customizePrototype" optional="true"/>[m
             <sequential>[m
                 <property name="junit.forkmode" value="perTest"/>[m
[31m-                <junit dir="${work.dir}" errorproperty="tests.failed" failureproperty="tests.failed" fork="true" forkmode="${junit.forkmode}" showoutput="true" tempdir="${build.dir}">[m
[32m+[m[32m                <junit dir="${work.dir}" errorproperty="tests.failed" failureproperty="tests.failed" fork="true" forkmode="${junit.forkmode}" jvm="${platform.java}" showoutput="true" tempdir="${build.dir}">[m
                     <syspropertyset>[m
                         <propertyref prefix="test-sys-prop."/>[m
                         <mapper from="test-sys-prop.*" to="*" type="glob"/>[m
[36m@@ -619,7 +641,7 @@[m [mis divided into following sections:[m
                     </fileset>[m
                 </union>[m
                 <taskdef classname="org.testng.TestNGAntTask" classpath="${run.test.classpath}" name="testng"/>[m
[31m-                <testng classfilesetref="test.set" failureProperty="tests.failed" listeners="org.testng.reporters.VerboseReporter" methods="${testng.methods.arg}" mode="${testng.mode}" outputdir="${build.test.results.dir}" suitename="PuntoDeVenta" testname="TestNG tests" workingDir="${work.dir}">[m
[32m+[m[32m                <testng classfilesetref="test.set" failureProperty="tests.failed" jvm="${platform.java}" listeners="org.testng.reporters.VerboseReporter" methods="${testng.methods.arg}" mode="${testng.mode}" outputdir="${build.test.results.dir}" suitename="PuntoDeVenta" testname="TestNG tests" workingDir="${work.dir}">[m
                     <xmlfileset dir="${build.test.classes.dir}" includes="@{testincludes}"/>[m
                     <propertyset>[m
                         <propertyref prefix="test-sys-prop."/>[m
[36m@@ -850,6 +872,9 @@[m [mis divided into following sections:[m
                     <classpath>[m
                         <path path="@{classpath}"/>[m
                     </classpath>[m
[32m+[m[32m                    <bootclasspath>[m
[32m+[m[32m                        <path path="${platform.bootcp}"/>[m
[32m+[m[32m                    </bootclasspath>[m
                 </nbjpdastart>[m
             </sequential>[m
         </macrodef>[m
[36m@@ -899,7 +924,7 @@[m [mis divided into following sections:[m
             <attribute default="jvm" name="jvm"/>[m
             <element name="customize" optional="true"/>[m
             <sequential>[m
[31m-                <java classname="@{classname}" dir="${work.dir}" failonerror="${java.failonerror}" fork="true" module="@{modulename}">[m
[32m+[m[32m                <java classname="@{classname}" dir="${work.dir}" failonerror="${java.failonerror}" fork="true" jvm="${platform.java}" module="@{modulename}">[m
                     <classpath>[m
                         <path path="@{classpath}"/>[m
                     </classpath>[m
[36m@@ -933,7 +958,7 @@[m [mis divided into following sections:[m
             <attribute default="jvm" name="jvm"/>[m
             <element name="customize" optional="true"/>[m
             <sequential>[m
[31m-                <java classname="@{classname}" dir="${work.dir}" failonerror="${java.failonerror}" fork="true">[m
[32m+[m[32m                <java classname="@{classname}" dir="${work.dir}" failonerror="${java.failonerror}" fork="true" jvm="${platform.java}">[m
                     <classpath>[m
                         <path path="@{classpath}"/>[m
                     </classpath>[m
[36m@@ -965,7 +990,7 @@[m [mis divided into following sections:[m
             <attribute default="jvm" name="jvm"/>[m
             <element name="customize" optional="true"/>[m
             <sequential>[m
[31m-                <java classname="@{classname}" dir="${work.dir}" failonerror="${java.failonerror}" fork="true">[m
[32m+[m[32m                <java classname="@{classname}" dir="${work.dir}" failonerror="${java.failonerror}" fork="true" jvm="${platform.java}">[m
                     <jvmarg line="${endorsed.classpath.cmd.line.arg}"/>[m
                     <jvmarg value="-Dfile.encoding=${runtime.encoding}"/>[m
                     <redirector errorencoding="${runtime.encoding}" inputencoding="${runtime.encoding}" outputencoding="${runtime.encoding}"/>[m
[36m@@ -1199,7 +1224,7 @@[m [mis divided into following sections:[m
         <j2seproject3:copylibs manifest="${tmp.manifest.file}"/>[m
         <echo level="info">To run this application from the command line without Ant, try:</echo>[m
         <property location="${dist.jar}" name="dist.jar.resolved"/>[m
[31m-        <echo level="info">java -jar "${dist.jar.resolved}"</echo>[m
[32m+[m[32m        <echo level="info">${platform.java} -jar "${dist.jar.resolved}"</echo>[m
     </target>[m
     <target depends="init,compile,-pre-pre-jar,-pre-jar,-do-jar-create-manifest,-do-jar-copy-manifest,-do-jar-set-mainclass,-do-jar-set-profile,-do-jar-set-splashscreen,-check-do-mkdist" if="do.archive" name="-do-jar-jar" unless="do.mkdist">[m
         <j2seproject1:jar manifest="${tmp.manifest.file}"/>[m
[36m@@ -1301,8 +1326,8 @@[m [mis divided into following sections:[m
                 <isset property="main.class.available"/>[m
             </and>[m
         </condition>[m
[31m-        <property name="platform.jlink" value="${jdk.home}/bin/jlink"/>[m
[31m-        <property name="jlink.systemmodules.internal" value="${jdk.home}/jmods"/>[m
[32m+[m[32m        <property name="platform.jlink" value="${platform.home}/bin/jlink"/>[m
[32m+[m[32m        <property name="jlink.systemmodules.internal" value="${platform.home}/jmods"/>[m
         <exec executable="${platform.jlink}">[m
             <arg value="--module-path"/>[m
             <arg path="${jlink.systemmodules.internal}:${run.modulepath}:${dist.jar}"/>[m
[36m@@ -1495,16 +1520,19 @@[m [mis divided into following sections:[m
                 </not>[m
             </and>[m
         </condition>[m
[32m+[m[32m        <exec executable="${platform.java}" failonerror="false" outputproperty="platform.version.output">[m
[32m+[m[32m            <arg value="-version"/>[m
[32m+[m[32m        </exec>[m
         <condition else="" property="bug5101868workaround" value="*.java">[m
[31m-            <matches pattern="1\.[56](\..*)?" string="${java.version}"/>[m
[32m+[m[32m            <matches multiline="true" pattern="1\.[56](\..*)?" string="${platform.version.output}"/>[m
         </condition>[m
         <condition else="" property="javadoc.html5.cmd.line.arg" value="-html5">[m
             <and>[m
                 <isset property="javadoc.html5"/>[m
[31m-                <available file="${jdk.home}${file.separator}lib${file.separator}jrt-fs.jar"/>[m
[32m+[m[32m                <available file="${platform.home}${file.separator}lib${file.separator}jrt-fs.jar"/>[m
             </and>[m
         </condition>[m
[31m-        <javadoc additionalparam="-J-Dfile.encoding=${file.encoding} ${javadoc.additionalparam}" author="${javadoc.author}" charset="UTF-8" destdir="${dist.javadoc.dir}" docencoding="UTF-8" encoding="${javadoc.encoding.used}" failonerror="true" noindex="${javadoc.noindex}" nonavbar="${javadoc.nonavbar}" notree="${javadoc.notree}" private="${javadoc.private}" source="${javac.source}" splitindex="${javadoc.splitindex}" use="${javadoc.use}" useexternalfile="true" version="${javadoc.version}" windowtitle="${javadoc.windowtitle}">[m
[32m+[m[32m        <javadoc additionalparam="-J-Dfile.encoding=${file.encoding} ${javadoc.additionalparam}" author="${javadoc.author}" charset="UTF-8" destdir="${dist.javadoc.dir}" docencoding="UTF-8" encoding="${javadoc.encoding.used}" executable="${platform.javadoc}" failonerror="true" noindex="${javadoc.noindex}" nonavbar="${javadoc.nonavbar}" notree="${javadoc.notree}" private="${javadoc.private}" source="${javac.source}" splitindex="${javadoc.splitindex}" use="${javadoc.use}" useexternalfile="true" version="${javadoc.version}" windowtitle="${javadoc.windowtitle}">[m
             <classpath>[m
                 <path path="${javac.classpath}"/>[m
             </classpath>[m
[1mdiff --git a/nbproject/genfiles.properties b/nbproject/genfiles.properties[m
[1mindex b03403f..3da3afc 100644[m
[1m--- a/nbproject/genfiles.properties[m
[1m+++ b/nbproject/genfiles.properties[m
[36m@@ -1,8 +1,8 @@[m
[31m-build.xml.data.CRC32=33902741[m
[32m+[m[32mbuild.xml.data.CRC32=8b0e39dc[m
 build.xml.script.CRC32=429eecb2[m
[31m-build.xml.stylesheet.CRC32=f85dc8f2@1.114.0.48[m
[32m+[m[32mbuild.xml.stylesheet.CRC32=f85dc8f2@1.112.0.48[m
 # This file is used by a NetBeans-based IDE to track changes in generated files such as build-impl.xml.[m
 # Do not edit this file. You may delete it but then the IDE will never regenerate such files for you.[m
[31m-nbproject/build-impl.xml.data.CRC32=33902741[m
[31m-nbproject/build-impl.xml.script.CRC32=52a112dc[m
[31m-nbproject/build-impl.xml.stylesheet.CRC32=12e0a6c2@1.114.0.48[m
[32m+[m[32mnbproject/build-impl.xml.data.CRC32=8b0e39dc[m
[32m+[m[32mnbproject/build-impl.xml.script.CRC32=8b2a228b[m
[32m+[m[32mnbproject/build-impl.xml.stylesheet.CRC32=12e0a6c2@1.112.0.48[m
[1mdiff --git a/nbproject/project.properties b/nbproject/project.properties[m
[1mindex 1a49af7..06b85a7 100644[m
[1m--- a/nbproject/project.properties[m
[1m+++ b/nbproject/project.properties[m
[36m@@ -49,8 +49,8 @@[m [mjavac.modulepath=[m
 javac.processormodulepath=[m
 javac.processorpath=\[m
     ${javac.classpath}[m
[31m-javac.source=25[m
[31m-javac.target=25[m
[32m+[m[32mjavac.source=24[m
[32m+[m[32mjavac.target=24[m
 javac.test.classpath=\[m
     ${javac.classpath}:\[m
     ${build.classes.dir}[m
[36m@@ -80,7 +80,7 @@[m [mmain.class=Main.Main[m
 manifest.file=manifest.mf[m
 meta.inf.dir=${src.dir}/META-INF[m
 mkdist.disabled=false[m
[31m-platform.active=default_platform[m
[32m+[m[32mplatform.active=JDK_24[m
 run.classpath=\[m
     ${javac.classpath}:\[m
     ${build.classes.dir}[m
[1mdiff --git a/nbproject/project.xml b/nbproject/project.xml[m
[1mindex 957d820..d20d85b 100644[m
[1m--- a/nbproject/project.xml[m
[1m+++ b/nbproject/project.xml[m
[36m@@ -4,6 +4,7 @@[m
     <configuration>[m
         <data xmlns="http://www.netbeans.org/ns/j2se-project/3">[m
             <name>PuntoDeVenta</name>[m
[32m+[m[32m            <explicit-platform explicit-source-supported="true"/>[m
             <source-roots>[m
                 <root id="src.dir"/>[m
             </source-roots>[m
[1mdiff --git a/src/Controllers/SettingsControllers.java b/src/Controllers/SettingsControllers.java[m
[1mindex 0b216a5..68c54a1 100644[m
[1m--- a/src/Controllers/SettingsControllers.java[m
[1m+++ b/src/Controllers/SettingsControllers.java[m
[36m@@ -72,16 +72,16 @@[m [mpublic class SettingsControllers  implements MouseListener{ //implementar los ev[m
 //            views.panelBtnEmployees.setBackground(new Color (227,218,201));[m
 //        }[m
         else if(e.getSource() == views.jLabelEmployees){[m
[31m-            views.panelBtnSuppliers.setBackground(new Color (227,218,201));[m
[32m+[m[32m            views.panelBtnEmployees.setBackground(new Color (227,218,201));[m
         }[m
         else if(e.getSource() == views.jLabelSuppliers){[m
[31m-            views.panelBtnCategories.setBackground(new Color (227,218,201));[m
[32m+[m[32m            views.panelBtnSuppliers.setBackground(new Color (227,218,201));[m
         }[m
         else if(e.getSource () == views.jLabelCategories){[m
[31m-            views.panelBtnReports.setBackground(new Color (227,218,201));[m
[32m+[m[32m            views.panelBtnCategories.setBackground(new Color (227,218,201));[m
         }[m
         else if(e.getSource() == views. jLabelReports){[m
[31m-            views.panelBtnSettings.setBackground(new Color (227,218,201));[m
[32m+[m[32m            views.panelBtnReports.setBackground(new Color (227,218,201));[m
         }[m
         else if( e.getSource() == views.jLabelSettings){[m
             views.panelBtnSettings.setBackground(new Color (227,218,201));[m
[36m@@ -104,16 +104,16 @@[m [mpublic class SettingsControllers  implements MouseListener{ //implementar los ev[m
 //            views.panelBtnEmployees.setBackground(new Color (140,113,97));[m
 //        }[m
         else if(e.getSource() == views.jLabelEmployees){[m
[31m-            views.panelBtnSuppliers.setBackground(new Color (140,113,97));[m
[32m+[m[32m            views.panelBtnEmployees.setBackground(new Color (140,113,97));[m
         }[m
         else if(e.getSource() == views.jLabelCategories){[m
[31m-            views.panelBtnReports.setBackground(new Color (140,113,97));[m
[32m+[m[32m            views.panelBtnCategories.setBackground(new Color (140,113,97));[m
         }[m
         else if(e.getSource() == views.jLabelSuppliers){[m
[31m-            views.panelBtnCategories.setBackground(new Color(140,113,97));[m
[32m+[m[32m            views.panelBtnSuppliers.setBackground(new Color(140,113,97));[m
         }[m
         else if(e.getSource() == views.jLabelReports){[m
[31m-            views.panelBtnSettings.setBackground(new Color (140,113,97));[m
[32m+[m[32m            views.panelBtnReports.setBackground(new Color (140,113,97));[m
         }[m
         else if(e.getSource() == views.jLabelSettings){[m
             views.panelBtnSettings.setBackground(new Color (140,113,97));[m
[1mdiff --git a/src/Controllers/SuppliersController.java b/src/Controllers/SuppliersController.java[m
[1mindex d2a4800..20f0888 100644[m
[1m--- a/src/Controllers/SuppliersController.java[m
[1m+++ b/src/Controllers/SuppliersController.java[m
[36m@@ -1,5 +1,7 @@[m
 package Controllers;[m
 [m
[32m+[m[32mimport Models.Categories;[m
[32m+[m[32mimport Models.DynamicComboBox;[m
 import static Models.EmployeesDao.role_user;[m
 import Models.Suppliers;[m
 import Models.SuppliersDao;[m
[36m@@ -40,6 +42,7 @@[m [mpublic class SuppliersController implements ActionListener, MouseListener, KeyLi[m
         this.views.btnSupplierCancel.addActionListener(this);[m
         //Label Proveedores[m
         this.views.jLabelSuppliers.addMouseListener(this);[m
[32m+[m[32m        getSupplierName();[m
     }[m
     @Override[m
     public void actionPerformed(ActionEvent e) {[m
[36m@@ -220,5 +223,16 @@[m [mpublic class SuppliersController implements ActionListener, MouseListener, KeyLi[m
         }[m
     }[m
     [m
[32m+[m[32m       //Mostrar el nombre de proveedores[m
[32m+[m[32m    public void getSupplierName(){[m
[32m+[m[32m        List<Suppliers> list = supplierDao.listSuppliersQuery(views.txtSuppliersSearch.getText());[m
[32m+[m[32m        for(int i = 0; i < list.size(); i++){[m
[32m+[m[32m            int id = list.get(i).getId();[m
[32m+[m[32m            String name = list.get(i).getName();[m
[32m+[m[32m            views.cmbPurchaseSuppliers.addItem(new DynamicComboBox(id,name));[m
[32m+[m[32m        }[m
[32m+[m[32m    }[m
[32m+[m[41m    [m
[32m+[m[41m    [m
     [m
 }[m
[1mdiff --git a/src/Images/Zap.png b/src/Images/Zap.png[m
[1mindex 0598800..15c3756 100644[m
Binary files a/src/Images/Zap.png and b/src/Images/Zap.png differ
[1mdiff --git a/src/Models/PurchasesDao.java b/src/Models/PurchasesDao.java[m
[1mindex 8bf5f59..b6d0955 100644[m
[1m--- a/src/Models/PurchasesDao.java[m
[1m+++ b/src/Models/PurchasesDao.java[m
[36m@@ -28,7 +28,7 @@[m [mpublic class PurchasesDao {[m
 [m
     //Registrar compra[m
     public boolean registerPurchaseQuery(int supplier_id, int employee_id, double total) {[m
[31m-        String query = "INSERT INTO purchases (suppler_id, employee_id, total, created) VALUES (?,?,?,?)";[m
[32m+[m[32m        String query = "INSERT INTO purchases (supplier_id, employee_id, total, created) VALUES (?,?,?,?)";[m
         Timestamp dateTime = new Timestamp(new Date().getTime());[m
 [m
         try {[m
[36m@@ -49,7 +49,7 @@[m [mpublic class PurchasesDao {[m
 [m
     //Registrar detalles de la compra[m
     public boolean registerPurchaseDetailQuery(int purchase_id, double purchase_price, int purchase_amount, double purchase_subtotal, int product_id) {[m
[31m-        String query = "INSERT INTO purchases_details (purchase_id, purchase_price, purchase_amount, purchase_subtotal, purchase_date, purchase_id) VALUES (?,?,?,?,?,?)";[m
[32m+[m[32m        String query = "INSERT INTO purchase_details (purchase_id, purchase_price, purchase_amount, purchase_subtotal, product_id) VALUES (?,?,?,?,?)";[m
         Timestamp dateTime = new Timestamp(new Date().getTime());[m
 [m
         try {[m
[36m@@ -59,8 +59,7 @@[m [mpublic class PurchasesDao {[m
             pst.setDouble(2, purchase_price);[m
             pst.setInt(3, purchase_amount);[m
             pst.setDouble(4, purchase_subtotal);[m
[31m-            pst.setTimestamp(5, dateTime);[m
[31m-            pst.setInt(6, product_id);[m
[32m+[m[32m            pst.setInt(5, product_id);[m
 [m
             pst.execute();[m
             return true;[m
[1mdiff --git a/src/Views/SystemView.form b/src/Views/SystemView.form[m
[1mindex c221899..4f99c1c 100644[m
[1m--- a/src/Views/SystemView.form[m
[1m+++ b/src/Views/SystemView.form[m
[36m@@ -115,14 +115,14 @@[m
               <Group type="103" groupAlignment="0" attributes="0">[m
                   <Group type="102" attributes="0">[m
                       <EmptySpace min="-2" pref="25" max="-2" attributes="0"/>[m
[31m-                      <Component id="jLabelPurchases" pref="169" max="32767" attributes="0"/>[m
[32m+[m[32m                      <Component id="jLabelPurchases" max="32767" attributes="0"/>[m
                       <EmptySpace max="-2" attributes="0"/>[m
                   </Group>[m
               </Group>[m
             </DimensionLayout>[m
             <DimensionLayout dim="1">[m
               <Group type="103" groupAlignment="0" attributes="0">[m
[31m-                  <Component id="jLabelPurchases" alignment="0" pref="35" max="32767" attributes="0"/>[m
[32m+[m[32m                  <Component id="jLabelPurchases" alignment="0" max="32767" attributes="0"/>[m
               </Group>[m
             </DimensionLayout>[m
           </Layout>[m
[36m@@ -169,14 +169,14 @@[m
               <Group type="103" groupAlignment="0" attributes="0">[m
                   <Group type="102" alignment="1" attributes="0">[m
                       <EmptySpace min="-2" pref="25" max="-2" attributes="0"/>[m
[31m-                      <Component id="jLabelEmployees" pref="169" max="32767" attributes="0"/>[m
[32m+[m[32m                      <Component id="jLabelEmployees" max="32767" attributes="0"/>[m
                       <EmptySpace max="-2" attributes="0"/>[m
                   </Group>[m
               </Group>[m
             </DimensionLayout>[m
             <DimensionLayout dim="1">[m
               <Group type="103" groupAlignment="0" attributes="0">[m
[31m-                  <Component id="jLabelEmployees" alignment="1" pref="35" max="32767" attributes="0"/>[m
[32m+[m[32m                  <Component id="jLabelEmployees" alignment="1" max="32767" attributes="0"/>[m
               </Group>[m
             </DimensionLayout>[m
           </Layout>[m
[36m@@ -223,7 +223,7 @@[m
               <Group type="103" groupAlignment="0" attributes="0">[m
                   <Group type="102" alignment="1" attributes="0">[m
                       <EmptySpace min="-2" pref="25" max="-2" attributes="0"/>[m
[31m-                      <Component id="jLabelSuppliers" pref="169" max="32767" attributes="0"/>[m
[32m+[m[32m                      <Component id="jLabelSuppliers" max="32767" attributes="0"/>[m
                       <EmptySpace max="-2" attributes="0"/>[m
                   </Group>[m
               </Group>[m
[36m@@ -276,7 +276,7 @@[m
             <DimensionLayout dim="0">[m
               <Group type="103" groupAlignment="0" attributes="0">[m
                   <Group type="102" alignment="1" attributes="0">[m
[31m-                      <EmptySpace pref="26" max="32767" attributes="0"/>[m
[32m+[m[32m                      <EmptySpace max="32767" attributes="0"/>[m
                       <Component id="jLabelCategories" min="-2" pref="168" max="-2" attributes="0"/>[m
                       <EmptySpace max="-2" attributes="0"/>[m
                   </Group>[m
[36m@@ -284,7 +284,7 @@[m
             </DimensionLayout>[m
             <DimensionLayout dim="1">[m
               <Group type="103" groupAlignment="0" attributes="0">[m
[31m-                  <Component id="jLabelCategories" alignment="1" pref="35" max="32767" attributes="0"/>[m
[32m+[m[32m                  <Component id="jLabelCategories" alignment="1" max="32767" attributes="0"/>[m
               </Group>[m
             </DimensionLayout>[m
           </Layout>[m
[36m@@ -331,7 +331,7 @@[m
               <Group type="103" groupAlignment="0" attributes="0">[m
                   <Group type="102" alignment="1" attributes="0">[m
                       <EmptySpace min="-2" pref="25" max="-2" attributes="0"/>[m
[31m-                      <Component id="jLabelReports" pref="169" max="32767" attributes="0"/>[m
[32m+[m[32m                      <Component id="jLabelReports" max="32767" attributes="0"/>[m
                       <EmptySpace max="-2" attributes="0"/>[m
                   </Group>[m
               </Group>[m
[36m@@ -392,7 +392,7 @@[m
             </DimensionLayout>[m
             <DimensionLayout dim="1">[m
               <Group type="103" groupAlignment="0" attributes="0">[m
[31m-                  <Component id="jLabelSettings" alignment="1" pref="35" max="32767" attributes="0"/>[m
[32m+[m[32m                  <Component id="jLabelSettings" alignment="1" max="32767" attributes="0"/>[m
               </Group>[m
             </DimensionLayout>[m
           </Layout>[m
[36m@@ -442,14 +442,14 @@[m
               <Group type="103" groupAlignment="0" attributes="0">[m
                   <Group type="102" attributes="0">[m
                       <EmptySpace min="-2" pref="25" max="-2" attributes="0"/>[m
[31m-                      <Component id="jLabelSales" pref="169" max="32767" attributes="0"/>[m
[32m+[m[32m                      <Component id="jLabelSales" max="32767" attributes="0"/>[m
                       <EmptySpace max="-2" attributes="0"/>[m
                   </Group>[m
               </Group>[m
             </DimensionLayout>[m
             <DimensionLayout dim="1">[m
               <Group type="103" groupAlignment="0" attributes="0">[m
[31m-                  <Component id="jLabelSales" alignment="0" pref="35" max="32767" attributes="0"/>[m
[32m+[m[32m                  <Component id="jLabelSales" alignment="0" max="32767" attributes="0"/>[m
               </Group>[m
             </DimensionLayout>[m
           </Layout>[m
[36m@@ -493,16 +493,14 @@[m
       <SubComponents>[m
         <Component class="javax.swing.JLabel" name="jLabelLogo">[m
           <Properties>[m
[31m-            <Property name="background" type="java.awt.Color" editor="org.netbeans.beaninfo.editors.ColorEditor">[m
[31m-              <Color blue="61" green="71" red="8c" type="rgb"/>[m
[31m-            </Property>[m
[32m+[m[32m            <Property name="horizontalAlignment" type="int" value="0"/>[m
             <Property name="icon" type="javax.swing.Icon" editor="org.netbeans.modules.form.editors2.IconEditor">[m
[31m-              <Image iconType="3" name="/Images/Zap.png"/>[m
[32m+[m[32m              <Image iconType="3" name="/Images/zapateria1.png"/>[m
             </Property>[m
           </Properties>[m
           <Constraints>[m
             <Constraint layoutClass="org.netbeans.modules.form.compat2.layouts.DesignAbsoluteLayout" value="org.netbeans.modules.form.compat2.layouts.DesignAbsoluteLayout$AbsoluteConstraintsDescription">[m
[31m-              <AbsoluteConstraints x="20" y="0" width="220" height="150"/>[m
[32m+[m[32m              <AbsoluteConstraints x="0" y="0" width="200" height="100"/>[m
             </Constraint>[m
           </Constraints>[m
         </Component>[m
[36m@@ -687,7 +685,7 @@[m
                               <Component id="txtProductName" alignment="0" min="-2" pref="165" max="-2" attributes="0"/>[m
                               <Component id="txtProductPrice" min="-2" pref="165" max="-2" attributes="0"/>[m
                           </Group>[m
[31m-                          <EmptySpace min="0" pref="130" max="32767" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace min="0" pref="0" max="32767" attributes="0"/>[m
                           <Group type="103" groupAlignment="0" attributes="0">[m
                               <Group type="102" alignment="1" attributes="0">[m
                                   <Component id="jLabelCategory" min="-2" max="-2" attributes="0"/>[m
[36m@@ -720,7 +718,7 @@[m
                               </Group>[m
                               <Component id="btnCancelProduct" min="-2" pref="105" max="-2" attributes="0"/>[m
                           </Group>[m
[31m-                          <EmptySpace pref="25" max="32767" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace max="32767" attributes="0"/>[m
                       </Group>[m
                   </Group>[m
                 </DimensionLayout>[m
[36m@@ -755,7 +753,7 @@[m
                               <Component id="txtProductID" alignment="3" min="-2" pref="30" max="-2" attributes="0"/>[m
                               <Component id="btnDeleteProduct" alignment="3" min="-2" pref="30" max="-2" attributes="0"/>[m
                           </Group>[m
[31m-                          <EmptySpace pref="54" max="32767" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace max="32767" attributes="0"/>[m
                           <Component id="btnCancelProduct" min="-2" pref="30" max="-2" attributes="0"/>[m
                           <EmptySpace min="-2" pref="23" max="-2" attributes="0"/>[m
                       </Group>[m
[36m@@ -1095,12 +1093,12 @@[m
                       <Group type="102" alignment="0" attributes="0">[m
                           <EmptySpace min="-2" pref="20" max="-2" attributes="0"/>[m
                           <Group type="103" groupAlignment="0" attributes="0">[m
[31m-                              <Component id="jLabelPurchasesProductCode" alignment="0" min="-2" pref="120" max="-2" attributes="0"/>[m
                               <Component id="jLabelPurchasesProductName" alignment="0" min="-2" pref="120" max="-2" attributes="0"/>[m
                               <Component id="jLabelPurchasesProductQuantity" alignment="0" min="-2" pref="120" max="-2" attributes="0"/>[m
                               <Component id="jLabelPurchasesSupplier" alignment="0" min="-2" pref="120" max="-2" attributes="0"/>[m
[32m+[m[32m                              <Component id="jLabelPurchasesProductCode" min="-2" pref="129" max="-2" attributes="0"/>[m
                           </Group>[m
[31m-                          <EmptySpace min="-2" pref="15" max="-2" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace max="-2" attributes="0"/>[m
                           <Group type="103" groupAlignment="0" attributes="0">[m
                               <Component id="txtPurchaseProductCode" alignment="0" min="-2" pref="165" max="-2" attributes="0"/>[m
                               <Component id="txtPurchaseProductName" alignment="0" min="-2" pref="165" max="-2" attributes="0"/>[m
[36m@@ -1128,7 +1126,7 @@[m
                               <Component id="btnConfirmPurchase" min="-2" pref="105" max="-2" attributes="0"/>[m
                               <Component id="btnAddProductToBuy" min="-2" pref="105" max="-2" attributes="0"/>[m
                           </Group>[m
[31m-                          <EmptySpace pref="55" max="32767" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace max="32767" attributes="0"/>[m
                       </Group>[m
                   </Group>[m
                 </DimensionLayout>[m
[36m@@ -1143,7 +1141,7 @@[m
                               <Component id="txtPurchasePrice" alignment="3" min="-2" pref="30" max="-2" attributes="0"/>[m
                               <Component id="btnAddProductToBuy" alignment="3" min="-2" pref="30" max="-2" attributes="0"/>[m
                           </Group>[m
[31m-                          <EmptySpace min="-2" pref="29" max="-2" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace min="-2" pref="33" max="-2" attributes="0"/>[m
                           <Group type="103" groupAlignment="3" attributes="0">[m
                               <Component id="jLabelPurchasesProductName" alignment="3" min="-2" max="-2" attributes="0"/>[m
                               <Component id="txtPurchaseProductName" alignment="3" min="-2" pref="30" max="-2" attributes="0"/>[m
[36m@@ -1167,7 +1165,7 @@[m
                               <Component id="txtPurchasesTotalPay" alignment="3" min="-2" pref="30" max="-2" attributes="0"/>[m
                               <Component id="btnNewPurchase" alignment="3" min="-2" pref="30" max="-2" attributes="0"/>[m
                           </Group>[m
[31m-                          <EmptySpace pref="75" max="32767" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace max="32767" attributes="0"/>[m
                       </Group>[m
                   </Group>[m
                 </DimensionLayout>[m
[36m@@ -1180,6 +1178,9 @@[m
                     </Property>[m
                     <Property name="text" type="java.lang.String" value="Codigo de Producto:"/>[m
                   </Properties>[m
[32m+[m[32m                  <AuxValues>[m
[32m+[m[32m                    <AuxValue name="JavaCodeGenerator_VariableModifier" type="java.lang.Integer" value="1"/>[m
[32m+[m[32m                  </AuxValues>[m
                 </Component>[m
                 <Component class="javax.swing.JLabel" name="jLabelPurchasesProductName">[m
                   <Properties>[m
[36m@@ -1188,6 +1189,9 @@[m
                     </Property>[m
                     <Property name="text" type="java.lang.String" value="Producto:"/>[m
                   </Properties>[m
[32m+[m[32m                  <AuxValues>[m
[32m+[m[32m                    <AuxValue name="JavaCodeGenerator_VariableModifier" type="java.lang.Integer" value="1"/>[m
[32m+[m[32m                  </AuxValues>[m
                 </Component>[m
                 <Component class="javax.swing.JLabel" name="jLabelPurchasesProductQuantity">[m
                   <Properties>[m
[36m@@ -1196,6 +1200,9 @@[m
                     </Property>[m
                     <Property name="text" type="java.lang.String" value="Cantidad:"/>[m
                   </Properties>[m
[32m+[m[32m                  <AuxValues>[m
[32m+[m[32m                    <AuxValue name="JavaCodeGenerator_VariableModifier" type="java.lang.Integer" value="1"/>[m
[32m+[m[32m                  </AuxValues>[m
                 </Component>[m
                 <Component class="javax.swing.JLabel" name="jLabelPurchasesSupplier">[m
                   <Properties>[m
[36m@@ -1204,6 +1211,9 @@[m
                     </Property>[m
                     <Property name="text" type="java.lang.String" value="Proveedor:"/>[m
                   </Properties>[m
[32m+[m[32m                  <AuxValues>[m
[32m+[m[32m                    <AuxValue name="JavaCodeGenerator_VariableModifier" type="java.lang.Integer" value="1"/>[m
[32m+[m[32m                  </AuxValues>[m
                 </Component>[m
                 <Component class="javax.swing.JTextField" name="txtPurchaseProductCode">[m
                   <Properties>[m
[36m@@ -1211,6 +1221,9 @@[m
                       <Font name="Times New Roman" size="14" style="0"/>[m
                     </Property>[m
                   </Properties>[m
[32m+[m[32m                  <Events>[m
[32m+[m[32m                    <EventHandler event="actionPerformed" listener="java.awt.event.ActionListener" parameters="java.awt.event.ActionEvent" handler="txtPurchaseProductCodeActionPerformed"/>[m
[32m+[m[32m                  </Events>[m
                   <AuxValues>[m
                     <AuxValue name="JavaCodeGenerator_VariableModifier" type="java.lang.Integer" value="1"/>[m
                   </AuxValues>[m
[36m@@ -1248,7 +1261,7 @@[m
                     </Property>[m
                   </Properties>[m
                   <AuxValues>[m
[31m-                    <AuxValue name="JavaCodeGenerator_TypeParameters" type="java.lang.String" value="&lt;String&gt;"/>[m
[32m+[m[32m                    <AuxValue name="JavaCodeGenerator_TypeParameters" type="java.lang.String" value="&lt;Object&gt;"/>[m
                     <AuxValue name="JavaCodeGenerator_VariableModifier" type="java.lang.Integer" value="1"/>[m
                   </AuxValues>[m
                 </Component>[m
[36m@@ -1259,6 +1272,9 @@[m
                     </Property>[m
                     <Property name="text" type="java.lang.String" value="Precio de compra:"/>[m
                   </Properties>[m
[32m+[m[32m                  <AuxValues>[m
[32m+[m[32m                    <AuxValue name="JavaCodeGenerator_VariableModifier" type="java.lang.Integer" value="1"/>[m
[32m+[m[32m                  </AuxValues>[m
                 </Component>[m
                 <Component class="javax.swing.JLabel" name="jLabelPurchaseSubtotal">[m
                   <Properties>[m
[36m@@ -1267,6 +1283,9 @@[m
                     </Property>[m
                     <Property name="text" type="java.lang.String" value="Subtotal:"/>[m
                   </Properties>[m
[32m+[m[32m                  <AuxValues>[m
[32m+[m[32m                    <AuxValue name="JavaCodeGenerator_VariableModifier" type="java.lang.Integer" value="1"/>[m
[32m+[m[32m                  </AuxValues>[m
                 </Component>[m
                 <Component class="javax.swing.JLabel" name="jLabelPurchaseID">[m
                   <Properties>[m
[36m@@ -1275,6 +1294,9 @@[m
                     </Property>[m
                     <Property name="text" type="java.lang.String" value="ID:"/>[m
                   </Properties>[m
[32m+[m[32m                  <AuxValues>[m
[32m+[m[32m                    <AuxValue name="JavaCodeGenerator_VariableModifier" type="java.lang.Integer" value="1"/>[m
[32m+[m[32m                  </AuxValues>[m
                 </Component>[m
                 <Component class="javax.swing.JLabel" name="jLabelPurchaseTotalPay">[m
                   <Properties>[m
[36m@@ -1283,6 +1305,9 @@[m
                     </Property>[m
                     <Property name="text" type="java.lang.String" value="Total:"/>[m
                   </Properties>[m
[32m+[m[32m                  <AuxValues>[m
[32m+[m[32m                    <AuxValue name="JavaCodeGenerator_VariableModifier" type="java.lang.Integer" value="1"/>[m
[32m+[m[32m                  </AuxValues>[m
                 </Component>[m
                 <Component class="javax.swing.JTextField" name="txtPurchasePrice">[m
                   <Properties>[m
[36m@@ -1407,7 +1432,7 @@[m
 [m
               <Layout class="org.netbeans.modules.form.compat2.layouts.support.JScrollPaneSupportLayout"/>[m
               <SubComponents>[m
[31m-                <Component class="javax.swing.JTable" name="TableShopping">[m
[32m+[m[32m                <Component class="javax.swing.JTable" name="tableCompras">[m
                   <Properties>[m
                     <Property name="font" type="java.awt.Font" editor="org.netbeans.beaninfo.editors.FontEditor">[m
                       <Font name="Times New Roman" size="12" style="0"/>[m
[36m@@ -1841,7 +1866,7 @@[m
 [m
               <Layout class="org.netbeans.modules.form.compat2.layouts.support.JScrollPaneSupportLayout"/>[m
               <SubComponents>[m
[31m-                <Component class="javax.swing.JTable" name="jTable1">[m
[32m+[m[32m                <Component class="javax.swing.JTable" name="tableVentas">[m
                   <Properties>[m
                     <Property name="model" type="javax.swing.table.TableModel" editor="org.netbeans.modules.form.editors2.TableModelEditor">[m
                       <Table columnCount="6" rowCount="0">[m
[36m@@ -1969,14 +1994,14 @@[m
                               <Component id="txtEmployeeEmail" alignment="0" min="-2" pref="165" max="-2" attributes="0"/>[m
                               <Component id="txtEmployeePassword" alignment="0" min="-2" pref="165" max="-2" attributes="0"/>[m
                           </Group>[m
[31m-                          <EmptySpace pref="106" max="32767" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace max="32767" attributes="0"/>[m
                           <Group type="103" groupAlignment="0" attributes="0">[m
                               <Component id="btnEmployeeCancel" min="-2" pref="105" max="-2" attributes="0"/>[m
                               <Component id="btnEmployeeDelete" min="-2" pref="105" max="-2" attributes="0"/>[m
                               <Component id="btnEmployeeUpdate" min="-2" pref="105" max="-2" attributes="0"/>[m
                               <Component id="btnEmployeeRegister" min="-2" pref="105" max="-2" attributes="0"/>[m
                           </Group>[m
[31m-                          <EmptySpace pref="84" max="32767" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace max="32767" attributes="0"/>[m
                       </Group>[m
                   </Group>[m
                 </DimensionLayout>[m
[36m@@ -2399,7 +2424,7 @@[m
                               <Component id="jLabelSupplierEmail" alignment="0" min="-2" pref="90" max="-2" attributes="0"/>[m
                               <Component id="jLabelSupplierName" min="-2" pref="90" max="-2" attributes="0"/>[m
                           </Group>[m
[31m-                          <EmptySpace pref="18" max="32767" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace max="32767" attributes="0"/>[m
                           <Group type="103" groupAlignment="0" attributes="0">[m
                               <Group type="103" groupAlignment="1" attributes="0">[m
                                   <Component id="txtSupplierPhone" min="-2" pref="165" max="-2" attributes="0"/>[m
[36m@@ -2437,7 +2462,7 @@[m
                               </Group>[m
                               <Component id="btnSupplierCancel" min="-2" pref="105" max="-2" attributes="0"/>[m
                           </Group>[m
[31m-                          <EmptySpace pref="29" max="32767" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace max="32767" attributes="0"/>[m
                       </Group>[m
                   </Group>[m
                 </DimensionLayout>[m
[36m@@ -2474,7 +2499,7 @@[m
                               <Component id="txtSupplierEmail" alignment="3" min="-2" pref="30" max="-2" attributes="0"/>[m
                               <Component id="btnSupplierCancel" alignment="3" min="-2" pref="30" max="-2" attributes="0"/>[m
                           </Group>[m
[31m-                          <EmptySpace pref="20" max="32767" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace max="32767" attributes="0"/>[m
                       </Group>[m
                   </Group>[m
                 </DimensionLayout>[m
[36m@@ -2842,7 +2867,7 @@[m
                                   <Group type="103" groupAlignment="0" attributes="0">[m
                                       <Group type="102" attributes="0">[m
                                           <Component id="txtCategoryName" min="-2" pref="165" max="-2" attributes="0"/>[m
[31m-                                          <EmptySpace pref="91" max="32767" attributes="0"/>[m
[32m+[m[32m                                          <EmptySpace max="32767" attributes="0"/>[m
                                           <Component id="btnCategoryUpdate" min="-2" pref="105" max="-2" attributes="0"/>[m
                                       </Group>[m
                                       <Group type="102" alignment="0" attributes="0">[m
[36m@@ -2879,7 +2904,7 @@[m
                           </Group>[m
                           <EmptySpace min="-2" pref="29" max="-2" attributes="0"/>[m
                           <Component id="btnCategoryDelete" min="-2" pref="30" max="-2" attributes="0"/>[m
[31m-                          <EmptySpace pref="29" max="32767" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace max="32767" attributes="0"/>[m
                           <Component id="btn_cancel_category" min="-2" pref="30" max="-2" attributes="0"/>[m
                           <EmptySpace max="-2" attributes="0"/>[m
                       </Group>[m
[36m@@ -3323,7 +3348,7 @@[m
                                   <Component id="txtProfilePhone" min="-2" pref="165" max="-2" attributes="0"/>[m
                               </Group>[m
                           </Group>[m
[31m-                          <EmptySpace pref="248" max="32767" attributes="0"/>[m
[32m+[m[32m                          <EmptySpace max="32767" attributes="0"/>[m
                       </Group>[m
                   </Group>[m
                 </DimensionLayout>[m
[1mdiff --git a/src/Views/SystemView.java b/src/Views/SystemView.java[m
[1mindex 3454424..a148a7a 100644[m
[1m--- a/src/Views/SystemView.java[m
[1m+++ b/src/Views/SystemView.java[m
[36m@@ -1,12 +1,9 @@[m
[31m-/*[m
[31m- * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license[m
[31m- * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template[m
[31m- */[m
 package Views;[m
 [m
 import Controllers.CategoriesController;[m
 import Controllers.EmployeesController;[m
 import Controllers.ProductsController;[m
[32m+[m[32mimport Controllers.PurchasesController;[m
 import Controllers.SettingsControllers;[m
 import Controllers.SuppliersController;[m
 import Models.Categories;[m
[36m@@ -17,6 +14,8 @@[m [mimport static Models.EmployeesDao.Name_user;[m
 import static Models.EmployeesDao.role_user;[m
 import Models.Products;[m
 import Models.ProductsDao;[m
[32m+[m[32mimport Models.Purchases;[m
[32m+[m[32mimport Models.PurchasesDao;[m
 import Models.Suppliers;[m
 import Models.SuppliersDao;[m
 [m
[36m@@ -24,6 +23,7 @@[m [mimport Models.SuppliersDao;[m
  *[m
  * @author lesly[m
  */[m
[32m+[m
 public class SystemView extends javax.swing.JFrame {[m
 [m
     private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SystemView.class.getName());[m
[36m@@ -33,15 +33,18 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
     Employees employee = new Employees();[m
     EmployeesDao employeesDao = new EmployeesDao();[m
     //Proveedores[m
[31m-    Suppliers supplier= new Suppliers();[m
[31m-    SuppliersDao supplierDao= new SuppliersDao();[m
[32m+[m[32m    Suppliers supplier = new Suppliers();[m
[32m+[m[32m    SuppliersDao supplierDao = new SuppliersDao();[m
     //Categoria[m
     Categories category = new Categories();[m
     CategoriesDao categoryDao = new CategoriesDao();[m
     //Productos[m
     Products product = new Products();[m
     ProductsDao productDao = new ProductsDao();[m
[31m-    [m
[32m+[m[32m    //Compras[m
[32m+[m[32m    Purchases purchase = new Purchases();[m
[32m+[m[32m    PurchasesDao purchasesDao = new PurchasesDao();[m
[32m+[m
 [m
     public SystemView() {[m
         initComponents();[m
[36m@@ -68,11 +71,14 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
         //Controlador de Productos[m
         ProductsController product_section = new ProductsController(product, productDao, this) {};[m
         product_section.listAllProducts();[m
[32m+[m[32m        // Controlador de Compras[m
[32m+[m[32m        PurchasesController purchase_section = new PurchasesController(purchase, purchasesDao, this);[m
[32m+[m
     }[m
 [m
[31m-    public String titleInterface(){[m
[31m-        setTitle("Panel-"+role_user);[m
[31m-        label_name_employee.setText(Name_user);[m
[32m+[m[32m    public String titleInterface() {[m
[32m+[m[32m        setTitle("Panel - " + role_user);[m
[32m+[m[32m        label_name_employee.setText(Name_user);[m[41m  [m
         label_name_rol.setText(role_user);[m
         return role_user.trim();[m
     }[m
[36m@@ -151,7 +157,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
         btnRemovePurchase = new javax.swing.JButton();[m
         btnNewPurchase = new javax.swing.JButton();[m
         jScrollPaneShoppping = new javax.swing.JScrollPane();[m
[31m-        TableShopping = new javax.swing.JTable();[m
[32m+[m[32m        tableCompras = new javax.swing.JTable();[m
         panelSales = new javax.swing.JPanel();[m
         jPanel1 = new javax.swing.JPanel();[m
         jLabelSalesProductCode = new javax.swing.JLabel();[m
[36m@@ -179,7 +185,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
         btnSalesDelete = new javax.swing.JButton();[m
         btnSalesNew = new javax.swing.JButton();[m
         tableSales = new javax.swing.JScrollPane();[m
[31m-        jTable1 = new javax.swing.JTable();[m
[32m+[m[32m        tableVentas = new javax.swing.JTable();[m
         panelEmployees = new javax.swing.JPanel();[m
         panelEmployeesEdit = new javax.swing.JPanel();[m
         jLabelEmployeeId = new javax.swing.JLabel();[m
[36m@@ -313,12 +319,12 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
             panelBtnPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
             .addGroup(panelBtnPurchasesLayout.createSequentialGroup()[m
                 .addGap(25, 25, 25)[m
[31m-                .addComponent(jLabelPurchases, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)[m
[32m+[m[32m                .addComponent(jLabelPurchases, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
                 .addContainerGap())[m
         );[m
         panelBtnPurchasesLayout.setVerticalGroup([m
             panelBtnPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
[31m-            .addComponent(jLabelPurchases, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)[m
[32m+[m[32m            .addComponent(jLabelPurchases, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
         );[m
 [m
         panelBotones.add(panelBtnPurchases, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 200, 35));[m
[36m@@ -337,12 +343,12 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
             panelBtnEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
             .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBtnEmployeesLayout.createSequentialGroup()[m
                 .addGap(25, 25, 25)[m
[31m-                .addComponent(jLabelEmployees, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)[m
[32m+[m[32m                .addComponent(jLabelEmployees, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
                 .addContainerGap())[m
         );[m
         panelBtnEmployeesLayout.setVerticalGroup([m
             panelBtnEmployeesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
[31m-            .addComponent(jLabelEmployees, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)[m
[32m+[m[32m            .addComponent(jLabelEmployees, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
         );[m
 [m
         panelBotones.add(panelBtnEmployees, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 200, 200, 35));[m
[36m@@ -361,7 +367,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
             panelBtnSuppliersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
             .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBtnSuppliersLayout.createSequentialGroup()[m
                 .addGap(25, 25, 25)[m
[31m-                .addComponent(jLabelSuppliers, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)[m
[32m+[m[32m                .addComponent(jLabelSuppliers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
                 .addContainerGap())[m
         );[m
         panelBtnSuppliersLayout.setVerticalGroup([m
[36m@@ -384,13 +390,13 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
         panelBtnCategoriesLayout.setHorizontalGroup([m
             panelBtnCategoriesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
             .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBtnCategoriesLayout.createSequentialGroup()[m
[31m-                .addContainerGap(26, Short.MAX_VALUE)[m
[32m+[m[32m                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
                 .addComponent(jLabelCategories, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                 .addContainerGap())[m
         );[m
         panelBtnCategoriesLayout.setVerticalGroup([m
             panelBtnCategoriesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
[31m-            .addComponent(jLabelCategories, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)[m
[32m+[m[32m            .addComponent(jLabelCategories, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
         );[m
 [m
         panelBotones.add(panelBtnCategories, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 320, 200, 35));[m
[36m@@ -409,7 +415,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
             panelBtnReportsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
             .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBtnReportsLayout.createSequentialGroup()[m
                 .addGap(25, 25, 25)[m
[31m-                .addComponent(jLabelReports, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)[m
[32m+[m[32m                .addComponent(jLabelReports, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
                 .addContainerGap())[m
         );[m
         panelBtnReportsLayout.setVerticalGroup([m
[36m@@ -438,7 +444,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
         );[m
         panelBtnSettingsLayout.setVerticalGroup([m
             panelBtnSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
[31m-            .addComponent(jLabelSettings, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)[m
[32m+[m[32m            .addComponent(jLabelSettings, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
         );[m
 [m
         panelBotones.add(panelBtnSettings, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 440, 200, 35));[m
[36m@@ -457,12 +463,12 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
             panelBtnSalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
             .addGroup(panelBtnSalesLayout.createSequentialGroup()[m
                 .addGap(25, 25, 25)[m
[31m-                .addComponent(jLabelSales, javax.swing.GroupLayout.DEFAULT_SIZE, 169, Short.MAX_VALUE)[m
[32m+[m[32m                .addComponent(jLabelSales, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
                 .addContainerGap())[m
         );[m
         panelBtnSalesLayout.setVerticalGroup([m
             panelBtnSalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
[31m-            .addComponent(jLabelSales, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)[m
[32m+[m[32m            .addComponent(jLabelSales, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
         );[m
 [m
         panelBotones.add(panelBtnSales, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 140, 200, 35));[m
[36m@@ -472,9 +478,9 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
         panelLogo.setBackground(new java.awt.Color(140, 113, 97));[m
         panelLogo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());[m
 [m
[31m-        jLabelLogo.setBackground(new java.awt.Color(140, 113, 97));[m
[31m-        jLabelLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Zap.png"))); // NOI18N[m
[31m-        panelLogo.add(jLabelLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 220, 150));[m
[32m+[m[32m        jLabelLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);[m
[32m+[m[32m        jLabelLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/zapateria1.png"))); // NOI18N[m
[32m+[m[32m        panelLogo.add(jLabelLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 100));[m
 [m
         getContentPane().add(panelLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 100));[m
 [m
[36m@@ -618,7 +624,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                     .addComponent(txtProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(txtProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(txtProductPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[31m-                .addGap(0, 130, Short.MAX_VALUE)[m
[32m+[m[32m                .addGap(0, 0, Short.MAX_VALUE)[m
                 .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
                     .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()[m
                         .addComponent(jLabelCategory)[m
[36m@@ -642,7 +648,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                             .addComponent(btnUpdateProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                             .addComponent(btnDeleteProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)))[m
                     .addComponent(btnCancelProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[31m-                .addContainerGap(25, Short.MAX_VALUE))[m
[32m+[m[32m                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))[m
         );[m
         jPanel8Layout.setVerticalGroup([m
             jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
[36m@@ -670,7 +676,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                     .addComponent(jLabelID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(txtProductID, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(btnDeleteProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[31m-                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE)[m
[32m+[m[32m                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
                 .addComponent(btnCancelProduct, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                 .addGap(23, 23, 23))[m
         );[m
[36m@@ -723,6 +729,11 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
         jLabelPurchasesSupplier.setText("Proveedor:");[m
 [m
         txtPurchaseProductCode.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N[m
[32m+[m[32m        txtPurchaseProductCode.addActionListener(new java.awt.event.ActionListener() {[m
[32m+[m[32m            public void actionPerformed(java.awt.event.ActionEvent evt) {[m
[32m+[m[32m                txtPurchaseProductCodeActionPerformed(evt);[m
[32m+[m[32m            }[m
[32m+[m[32m        });[m
 [m
         txtPurchaseProductName.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N[m
 [m
[36m@@ -791,11 +802,11 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
             .addGroup(panelNewPurchasesLayout.createSequentialGroup()[m
                 .addGap(20, 20, 20)[m
                 .addGroup(panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
[31m-                    .addComponent(jLabelPurchasesProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(jLabelPurchasesProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(jLabelPurchasesProductQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)[m
[31m-                    .addComponent(jLabelPurchasesSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[31m-                .addGap(15, 15, 15)[m
[32m+[m[32m                    .addComponent(jLabelPurchasesSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)[m
[32m+[m[32m                    .addComponent(jLabelPurchasesProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[32m+[m[32m                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)[m
                 .addGroup(panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
                     .addComponent(txtPurchaseProductCode, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(txtPurchaseProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)[m
[36m@@ -819,7 +830,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                     .addComponent(btnRemovePurchase, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(btnConfirmPurchase, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(btnAddProductToBuy, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[31m-                .addContainerGap(55, Short.MAX_VALUE))[m
[32m+[m[32m                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))[m
         );[m
         panelNewPurchasesLayout.setVerticalGroup([m
             panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
[36m@@ -831,7 +842,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                     .addComponent(jLabelPurchasePrice)[m
                     .addComponent(txtPurchasePrice, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(btnAddProductToBuy, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[31m-                .addGap(29, 29, 29)[m
[32m+[m[32m                .addGap(33, 33, 33)[m
                 .addGroup(panelNewPurchasesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)[m
                     .addComponent(jLabelPurchasesProductName)[m
                     .addComponent(txtPurchaseProductName, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)[m
[36m@@ -852,13 +863,13 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                     .addComponent(jLabelPurchaseTotalPay)[m
                     .addComponent(txtPurchasesTotalPay, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(btnNewPurchase, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[31m-                .addContainerGap(75, Short.MAX_VALUE))[m
[32m+[m[32m                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))[m
         );[m
 [m
         panelShopping.add(panelNewPurchases, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 20, 920, 310));[m
 [m
[31m-        TableShopping.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N[m
[31m-        TableShopping.setModel(new javax.swing.table.DefaultTableModel([m
[32m+[m[32m        tableCompras.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N[m
[32m+[m[32m        tableCompras.setModel(new javax.swing.table.DefaultTableModel([m
             new Object [][] {[m
 [m
             },[m
[36m@@ -866,7 +877,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                 "Producto", "Precio", "Cantidad", "Subtotal", "Total", "Proveedor"[m
             }[m
         ));[m
[31m-        jScrollPaneShoppping.setViewportView(TableShopping);[m
[32m+[m[32m        jScrollPaneShoppping.setViewportView(tableCompras);[m
 [m
         panelShopping.add(jScrollPaneShoppping, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, 920, 140));[m
 [m
[36m@@ -1041,7 +1052,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
 [m
         panelSales.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 20, 920, 315));[m
 [m
[31m-        jTable1.setModel(new javax.swing.table.DefaultTableModel([m
[32m+[m[32m        tableVentas.setModel(new javax.swing.table.DefaultTableModel([m
             new Object [][] {[m
 [m
             },[m
[36m@@ -1057,7 +1068,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                 return canEdit [columnIndex];[m
             }[m
         });[m
[31m-        tableSales.setViewportView(jTable1);[m
[32m+[m[32m        tableSales.setViewportView(tableVentas);[m
 [m
         panelSales.add(tableSales, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, 910, 130));[m
 [m
[36m@@ -1172,13 +1183,13 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                     .addComponent(txtEmployeePhone, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(txtEmployeeEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(txtEmployeePassword, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[31m-                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 106, Short.MAX_VALUE)[m
[32m+[m[32m                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
                 .addGroup(panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
                     .addComponent(btnEmployeeCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(btnEmployeeDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(btnEmployeeUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(btnEmployeeRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[31m-                .addContainerGap(84, Short.MAX_VALUE))[m
[32m+[m[32m                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))[m
         );[m
         panelEmployeesEditLayout.setVerticalGroup([m
             panelEmployeesEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
[36m@@ -1326,7 +1337,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                     .addComponent(jLabelSupplierPhone)[m
                     .addComponent(jLabelSupplierEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(jLabelSupplierName, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[31m-                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)[m
[32m+[m[32m                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
                 .addGroup(panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
                     .addGroup(panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)[m
                         .addComponent(txtSupplierPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)[m
[36m@@ -1355,7 +1366,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                                 .addGap(108, 108, 108)[m
                                 .addComponent(btnSupplierRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))))[m
                     .addComponent(btnSupplierCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[31m-                .addContainerGap(29, Short.MAX_VALUE))[m
[32m+[m[32m                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))[m
         );[m
         panelSuppliersEditLayout.setVerticalGroup([m
             panelSuppliersEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
[36m@@ -1386,7 +1397,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                     .addComponent(jLabelSupplierEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(txtSupplierEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                     .addComponent(btnSupplierCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))[m
[31m-                .addContainerGap(20, Short.MAX_VALUE))[m
[32m+[m[32m                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))[m
         );[m
 [m
         panelSuppliers.add(panelSuppliersEdit, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 20, 920, 270));[m
[36m@@ -1475,7 +1486,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                         .addGroup(panelCategoryEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
                             .addGroup(panelCategoryEditLayout.createSequentialGroup()[m
                                 .addComponent(txtCategoryName, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)[m
[31m-                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 91, Short.MAX_VALUE)[m
[32m+[m[32m                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
                                 .addComponent(btnCategoryUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))[m
                             .addGroup(panelCategoryEditLayout.createSequentialGroup()[m
                                 .addComponent(txtCategoryID, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)[m
[36m@@ -1502,7 +1513,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                     .addComponent(btnCategoryUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))[m
                 .addGap(29, 29, 29)[m
                 .addComponent(btnCategoryDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)[m
[31m-                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)[m
[32m+[m[32m                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)[m
                 .addComponent(btn_cancel_category, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                 .addContainerGap())[m
         );[m
[36m@@ -1681,7 +1692,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
                         .addComponent(jLabelProfielPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)[m
                         .addGap(18, 18, 18)[m
                         .addComponent(txtProfilePhone, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))[m
[31m-                .addContainerGap(248, Short.MAX_VALUE))[m
[32m+[m[32m                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))[m
         );[m
         panelProfileEditLayout.setVerticalGroup([m
             panelProfileEditLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)[m
[36m@@ -1802,33 +1813,36 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
         // TODO add your handling code here:[m
     }//GEN-LAST:event_cmbEmployeeRoleActionPerformed[m
 [m
[32m+[m[32m    private void txtPurchaseProductCodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPurchaseProductCodeActionPerformed[m
[32m+[m[32m        // TODO add your handling code here:[m
[32m+[m[32m    }//GEN-LAST:event_txtPurchaseProductCodeActionPerformed[m
[32m+[m
     /**[m
      * @param args the command line arguments[m
      */[m
     public static void main(String args[]) {[m
[31m-        /* Set the Nimbus look and feel */[m
[31m-        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">[m
[31m-        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.[m
[32m+[m[32m    /* Set the Nimbus look and feel */[m
[32m+[m[32m    //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">[m
[32m+[m[32m    /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.[m
          * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html [m
[31m-         */[m
[31m-        try {[m
[31m-            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {[m
[31m-                if ("Nimbus".equals(info.getName())) {[m
[31m-                    javax.swing.UIManager.setLookAndFeel(info.getClassName());[m
[31m-                    break;[m
[31m-                }[m
[32m+[m[32m     */[m
[32m+[m[32m    try {[m
[32m+[m[32m        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {[m
[32m+[m[32m            if ("Nimbus".equals(info.getName())) {[m
[32m+[m[32m                javax.swing.UIManager.setLookAndFeel(info.getClassName());[m
[32m+[m[32m                break;[m
             }[m
[31m-        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {[m
[31m-            logger.log(java.util.logging.Level.SEVERE, null, ex);[m
         }[m
[31m-        //</editor-fold>[m
[31m-[m
[31m-        /* Create and display the form */[m
[31m-        java.awt.EventQueue.invokeLater(() -> new SystemView().setVisible(true));[m
[32m+[m[32m    } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {[m
[32m+[m[32m        logger.log(java.util.logging.Level.SEVERE, null, ex);[m
     }[m
[32m+[m[32m    //</editor-fold>[m
[32m+[m
[32m+[m[32m    /* Create and display the form */[m
[32m+[m[32m    java.awt.EventQueue.invokeLater(() -> new SystemView().setVisible(true));[m
[32m+[m[32m}[m
 [m
     // Variables declaration - do not modify//GEN-BEGIN:variables[m
[31m-    public javax.swing.JTable TableShopping;[m
     public javax.swing.JButton btnAddProductToBuy;[m
     public javax.swing.JButton btnCancelProduct;[m
     public javax.swing.JButton btnCategoryDelete;[m
[36m@@ -1857,7 +1871,7 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
     public javax.swing.JButton btn_cancel_category;[m
     public javax.swing.JComboBox<String> cmbEmployeeRole;[m
     public javax.swing.JComboBox<Object> cmbProductCategory;[m
[31m-    public javax.swing.JComboBox<String> cmbPurchaseSuppliers;[m
[32m+[m[32m    public javax.swing.JComboBox<Object> cmbPurchaseSuppliers;[m
     public javax.swing.JComboBox<String> cmbSupplierCity;[m
     public javax.swing.JButton jButton1;[m
     private javax.swing.JLabel jLabel1;[m
[36m@@ -1890,15 +1904,15 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
     private javax.swing.JLabel jLabelProfileName;[m
     private javax.swing.JLabel jLabelProfileNewPassword;[m
     private javax.swing.JLabel jLabelPurchaseHistory;[m
[31m-    private javax.swing.JLabel jLabelPurchaseID;[m
[31m-    private javax.swing.JLabel jLabelPurchasePrice;[m
[31m-    private javax.swing.JLabel jLabelPurchaseSubtotal;[m
[31m-    private javax.swing.JLabel jLabelPurchaseTotalPay;[m
[32m+[m[32m    public javax.swing.JLabel jLabelPurchaseID;[m
[32m+[m[32m    public javax.swing.JLabel jLabelPurchasePrice;[m
[32m+[m[32m    public javax.swing.JLabel jLabelPurchaseSubtotal;[m
[32m+[m[32m    public javax.swing.JLabel jLabelPurchaseTotalPay;[m
     public javax.swing.JLabel jLabelPurchases;[m
[31m-    private javax.swing.JLabel jLabelPurchasesProductCode;[m
[31m-    private javax.swing.JLabel jLabelPurchasesProductName;[m
[31m-    private javax.swing.JLabel jLabelPurchasesProductQuantity;[m
[31m-    private javax.swing.JLabel jLabelPurchasesSupplier;[m
[32m+[m[32m    public javax.swing.JLabel jLabelPurchasesProductCode;[m
[32m+[m[32m    public javax.swing.JLabel jLabelPurchasesProductName;[m
[32m+[m[32m    public javax.swing.JLabel jLabelPurchasesProductQuantity;[m
[32m+[m[32m    public javax.swing.JLabel jLabelPurchasesSupplier;[m
     public javax.swing.JLabel jLabelReports;[m
     public javax.swing.JLabel jLabelSales;[m
     private javax.swing.JLabel jLabelSalesAmount;[m
[36m@@ -1933,7 +1947,6 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
     private javax.swing.JScrollPane jScrollPaneShoppping;[m
     private javax.swing.JScrollPane jScrollPaneSuppliers;[m
     public javax.swing.JTabbedPane jTabbedPane1;[m
[31m-    public javax.swing.JTable jTable1;[m
     public javax.swing.JLabel label_name_employee;[m
     public javax.swing.JLabel label_name_rol;[m
     private javax.swing.JPanel panelBotones;[m
[36m@@ -1963,10 +1976,12 @@[m [mpublic class SystemView extends javax.swing.JFrame {[m
     public javax.swing.JTable tableAllPurchases;[m
     public javax.swing.JTable tableAllSales;[m
     public javax.swing.JTable tableCategory;[m
[32m+[m[32m    public javax.swing.JTable tableCompras;[m
     public javax.swing.JTable tableEmployees;[m
     public javax.swing.JTable tableProducts;[m
     public javax.swing.JScrollPane tableSales;[m
     public javax.swing.JTable tableSuppliers;[m
[32m+[m[32m    public javax.swing.JTable tableVentas;[m
     public javax.swing.JTextField txtCategoryID;[m
     public javax.swing.JTextField txtCategoryName;[m
     public javax.swing.JTextField txtEmployeId;[m
