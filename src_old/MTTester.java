import java.io.File;
import java.util.ArrayList;

public class MTTester {
	 public static void main (String[] args){
		 try{
			//read input params
			 String inputClass = args[0];
			 String inputXml = args[1];
			 //System.out.println(inputClass+"  "+inputData+"   "+inputXml);
			 File fileClass  = new File(".//src//"+inputClass+".class");
			 File fileXml  = new File(inputXml);
			 if (fileClass.exists()) {
				    System.out.println("a file or directory  exists");
				    	 if (fileXml.exists()) {
						    	System.out.println("a file or directory  exists");
						    	//xml parser values
						    	XmlParser xp = new XmlParser();
						    	String methodName = xp.xmlMethodName(inputXml);
						    	int param = xp.xmlParam(inputXml);
						    	ArrayList data_type = xp.xmlParamType(inputXml);
						    	ArrayList initial_data = xp.xmlMrDesc(inputXml);
							   //work starts from here
						    	ArrayList initial_inputdata = xp.xmlInitialInput(inputXml);
						    	
								//initial_input data
								//this loop run based on total number of initial test case
								initialTestInput testInput = new initialTestInput();
								for(int i =0;i<initial_inputdata.size();i++){
									System.out.println("TestCase"+(i+1)+"  started... \n");
									//MR list and constant values
									ArrayList mrList = (ArrayList)initial_data.get(0);
									//MR operator list
									ArrayList mrOperator = (ArrayList)initial_data.get(1);
									//System.out.println(mrList.get(i));
									System.out.println("Initial test input:"+initial_inputdata.get(i).toString());
									Object[] initial_input_data = testInput.initialTestInput(initial_inputdata.get(i), data_type);	
									for(int j=0;j<mrList.size();j++){
										ArrayList mrdesc = (ArrayList)mrList.get(j);
										Object[] followup_input_data = testInput.followupTestInput(initial_input_data, mrdesc, data_type);
										boolean result = testInput.runTest(inputClass, methodName, initial_input_data,followup_input_data,mrOperator.get(j).toString());
									if(result==true){
										System.out.println("Test case passed");
									}else{
										System.out.println("Test case failed");
									}
										
									}
								}
								
						    }else{
						    	System.out.println("Xml file not found");
						    }  
				}else{
					System.out.println(inputClass+".class file not found");
				}
		 }catch(Exception e){
			 
		 } 
	 }

}
