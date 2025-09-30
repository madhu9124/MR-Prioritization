MTTester::
---------------
---------------
Required files:
----------------
1.MTTester.jar
2.Class file to test
3.Xml file containing test cases 

How to run a MTTester.jar file from command line?
-----------------------------------------------------
Step 1:
create a 'src' folder inside the path of the MTTester.jar file.
Step 2:
Copy the class file under test in the 'src' folder. e.g. MethodCollection2.class
Step 3:
Start command prompt and go the location where MTTester.jar file is.
Step 4:
Type "java -cp file\path\of\MTTester.jar -jar MTTester.jar classFileName location\of\xml\file\with\filename.xml"

e.g."java -cp c:\MTTester\MTTester.jar -jar MTTester.jar MethodCollection2 c:\MTTester\add_values.xml"

D:\Dropbox\javaproject\METTester\add_values.xml
D:\Dropbox\javaproject\METTester\manhattan_dist.xml
D:\Dropbox\javaproject\METTester\find_median.xml

D:\MetaTest\find_median.xml
set CLASSPATH=%CLASSPATH%;D:\Dropbox\javaproject\MetaTest\mujava.jar;D:\Dropbox\javaproject\MetaTest\lib\openjava.jar;D:\Dropbox\javaproject\MetaTest\lib\tools.jar;D:\Dropbox\javaproject\MetaTest\lib\commons-io-2.11.0.jar;D:\Dropbox\javaproject\MetaTest\lib\junit-4.10.jar;D:\Dropbox\javaproject\MetaTest\lib\hamcrest-core-1.3.jar