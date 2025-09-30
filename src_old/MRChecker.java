import java.lang.reflect.*;
import java.lang.Integer;
import java.util.*;
public class MRChecker {
	
	public enum MR{per,add,mul,inc,inv,exc};
	
	public static void main(String[] args) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException
	{
		Class myClass = subTest.class;
		Method[] method = myClass.getDeclaredMethods();
		
		 //checkMR(method[1],MR.add);
		 
		 
		 for(int i=0;i<method.length;i++)
		 {
			 System.out.println("===================================================");
			 System.out.println("Checking MRs for method: "+method[i]);
			 for (MR mr : MR.values())
			 {
			 	//MR mr=MR.add;	
				 System.out.println("Checking MR:"+mr);
				 System.out.println("-------------------");
				 int cntEq=0;
				 int cntGt=0;
				 int cntLt=0;
				 int probs=0;
				 int nans=0;
				 for(int j=0;j<100;j++)
				 {
					 int r=checkMR(method[i],mr);
					 if(r==0)
						 cntEq++;
					 if(r==1)
						 cntGt++;
					 if(r==-1)
						 cntLt++;
					 if(r==-2 || r==-3||r==-4)
						 //System.out.println(r);
						 probs++;
					 if(r==-5)
						 nans++;
						  
				 }
				 System.out.println("Num equal="+cntEq);
				 System.out.println("Num gt="+cntGt);
				 System.out.println("Num lt="+cntLt);
				 System.out.println("Num probs="+probs);
				 System.out.println("Num nans="+nans);
				 System.out.println("");
			 }
			 System.out.println("");
		 }
		 
			
		 
	}
	
	public static int checkMR(Method m, MR mr)
	{
		
		Class[] parameterTypes = m.getParameterTypes();
		Class returnType = m.getReturnType();
		
		//Type[] gpType = method[i].getGenericParameterTypes();
		Object[] methodData=new Object[parameterTypes.length]; 
		Object[] methodFollowupData=new Object[parameterTypes.length]; 
		Random randSize=new Random();
		int size=randSize.nextInt(10)+3;
		for(int j=0;j<parameterTypes.length;j++)
		{
			//System.out.println("\tParameterType:"+parameterTypes[j]);
			Class param=parameterTypes[j];
			
			
			//System.out.println("\tGenericParameterType:"+gpType[j]);
			if (param.isArray())
			{
				
				Class type=param.getComponentType();
				if(type==Integer.TYPE)
				{
					int[] initialip=(int[])createArrayInput(type,size);
					methodData[j]=initialip;
					methodFollowupData[j]=(int[])createFollowupInput(initialip,mr);
				}
				if(type==Double.TYPE)
				{
					double[] initialip=(double[])createArrayInput(type,size);
					
					/*System.out.println("initial");
					for(int i=0;i<initialip.length;i++)
					{
						System.out.println(initialip[i]);
					}*/
					methodData[j]=initialip;
					double[] followupip=(double[])createFollowupInput(initialip,mr);
					
					/*System.out.println(mr);
					System.out.println("followup");
					for(int i=0;i<followupip.length;i++)
					{
						System.out.println(followupip[i]);
					}*/
					methodFollowupData[j]=followupip;
				}
				if(type==Boolean.TYPE)
				{
					boolean[] initialip=(boolean[])createArrayInput(type,size);
					methodData[j]=initialip;
					methodFollowupData[j]=(boolean[])createFollowupInput(initialip,mr);
				}
				if(type==Long.TYPE)
				{
					long[] initialip=(long[])createArrayInput(type,size);
					methodData[j]=initialip;
					methodFollowupData[j]=(long[])createFollowupInput(initialip,mr);
				}
				
			}
			else if(param==Integer.TYPE)
			{
				Random rInt=new Random();
				int num=rInt.nextInt(1001)+1;
				methodData[j]=num;
				methodFollowupData[j]=num;
			}
			else if(param==Double.TYPE)
			{
				Random rD=new Random();
				double num=rD.nextDouble()*1000+1;
				methodData[j]=num;
				methodFollowupData[j]=num;
			}
			else if(param==Long.TYPE)
			{
				Random rD=new Random();
				long num=rD.nextLong()+1;
				methodData[j]=num;
				methodFollowupData[j]=num;
			}
			else
				System.out.println("\t\t*******Unhandled type found"+param);
		}
		Object result=null;
		Object resultFollowup=null;
		/*System.out.println("method data");
		for(int i=0;i<methodData.length;i++)
		{
			System.out.println(methodData[i]);
		}
		System.out.println("method followup data");
		for(int i=0;i<methodFollowupData.length;i++)
		{
			System.out.println(methodFollowupData[i]);
		}*/
		try {
			result = m.invoke (null, methodData);
			resultFollowup=m.invoke (null, methodFollowupData);
		
			
		} catch (IllegalArgumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if (returnType.isArray())
		{
			Class arrType=returnType.getComponentType();
			if(arrType==Integer.TYPE)
			{
				int[] newResult=(int[])result;
				int[] newResultFollowup=(int[])resultFollowup;
				int mrResult=checkResult(newResult,newResultFollowup);
				/*
				System.out.println("********"+mrResult);
				for(int k=0;k<newResult.length;k++)
				{
					System.out.println(newResult[k]);
				}
				for(int k=0;k<newResultFollowup.length;k++)
				{
					System.out.println(newResultFollowup[k]);
				}*/
				return mrResult;
			}
			else if(arrType==Double.TYPE)
			{
				double[] newResult=(double[])result;
				double[] newResultFollowup=(double[])resultFollowup;
				int mrResult=checkResult(newResult,newResultFollowup);
				/*
				System.out.println("********"+mrResult);
				for(int k=0;k<newResult.length;k++)
				{
					System.out.println(newResult[k]);
				}
				for(int k=0;k<newResultFollowup.length;k++)
				{
					System.out.println(newResultFollowup[k]);
				}*/
				return mrResult;
			}
			else if(arrType==Boolean.TYPE)
			{
				boolean[] newResult=(boolean[])result;
				boolean[] newResultFollowup=(boolean[])resultFollowup;
				int mrResult=checkResult(newResult,newResultFollowup);
				/*
				System.out.println("********"+mrResult);
				for(int k=0;k<newResult.length;k++)
				{
					System.out.println(newResult[k]);
				}
				for(int k=0;k<newResultFollowup.length;k++)
				{
					System.out.println(newResultFollowup[k]);
				}*/
				return mrResult;
				
			}
			else 
			{
				System.out.println("Unhandled array result type");
				return -3;
			}
			
		}
		else if(returnType==Integer.TYPE) 
		{
			int newResult=(Integer)result;
			int newResultFollowup=(Integer)resultFollowup;
			int mrResult=checkResult(newResult,newResultFollowup);
			//System.out.println("********"+mrResult);
			return mrResult;
		}
		else if(returnType==Double.TYPE) 
		{
			double newResult=(Double)result;
			double newResultFollowup=(Double)resultFollowup;
			int mrResult=checkResult(newResult,newResultFollowup);
			//System.out.println("********"+mrResult);
			return mrResult;
		}
		else if(returnType==Boolean.TYPE) 
		{
			boolean newResult=(Boolean)result;
			boolean newResultFollowup=(Boolean)resultFollowup;
			int mrResult=checkResult(newResult,newResultFollowup);
			//System.out.println("********"+mrResult);
			return mrResult;
		}
		else 
		{
			System.out.println("Unhandled result non-array type");
			return -4;
		}
			
	}
	
	public static Object createArrayInput(Class type,int size)
	{
		if(type==Integer.TYPE)
		{
			//System.out.println("\t\tInteger array found: "+Integer.TYPE);
			Random rand=new Random();
			int[] a=new int[size];
			for(int i=0;i<a.length;i++)
			{
				a[i]=rand.nextInt(10)+1;
				
			}
			Object paramIntArr=a;
			
			return paramIntArr;
		}
		else if(type==Double.TYPE)
		{
			Random rand=new Random();
			double[] a=new double[size];
			for(int i=0;i<a.length;i++)
			{
				a[i]=rand.nextDouble()*10+1;
				
			}
			Object paramDoubleArr=a;
			
			return paramDoubleArr;
		}
		else if(type==Boolean.TYPE)
		{
			Random rand=new Random();
			boolean[] a=new boolean[size];
			for(int i=0;i<a.length;i++)
			{
				a[i]=rand.nextBoolean();
				
			}
			Object paramBoolArr=a;
			
			return paramBoolArr;
		}
		else if(type==Long.TYPE)
		{
			Random rand=new Random();
			long[] a=new long[size];
			for(int i=0;i<a.length;i++)
			{
				a[i]=rand.nextLong()+1;
				
			}
			Object paramLongArr=a;
			
			return paramLongArr;
		}
		else return null;
	}
	
	public static Object createFollowupInput(Object o, MR mr)
	{
		if (o instanceof int[])
		{
			int[] initialtc=(int[])o;
			int[] followuptc;
			
			switch(mr)
			{
			case add:
				followuptc=new int[initialtc.length];
				Random r=new Random();
				int k=r.nextInt(10);
				for(int i=0;i<initialtc.length;i++)
				{
					followuptc[i]=initialtc[i]+k;
				}
				return followuptc;
			case mul:
				followuptc=new int[initialtc.length];
				Random r2=new Random();
				int k2=r2.nextInt(10)+1;
				for(int i=0;i<initialtc.length;i++)
				{
					followuptc[i]=initialtc[i]*k2;
				}
				return followuptc;			
			case per:
				followuptc=new int[initialtc.length];
				System.arraycopy(initialtc, 0, followuptc, 0, initialtc.length);
				Random rnd = new Random();
			    for (int i = followuptc.length - 1; i > 0; i--)
			    {
			      int index = rnd.nextInt(i + 1);
			      // Simple swap
			      int a = followuptc[index];
			      followuptc[index] = followuptc[i];
			      followuptc[i] = a;
			    }
				return followuptc;
			case inc:
				followuptc=new int[initialtc.length+1];
				for(int i=0;i<initialtc.length;i++)
				{
					followuptc[i]=initialtc[i];
				}
				Random r3=new Random();
				followuptc[followuptc.length-1]=r3.nextInt(10);
				return followuptc;
			case inv:
				followuptc=new int[initialtc.length];
				for(int i=0;i<initialtc.length;i++)
				{
					followuptc[i]=1/initialtc[i];
				}
				return followuptc;
			case exc:
				followuptc=new int[initialtc.length-1];
				for(int i=0;i<followuptc.length;i++)
				{
					followuptc[i]=initialtc[i];
				}
				return followuptc;
			}
			
		}
		else if (o instanceof double[])
		{
			double[] initialtc=(double[])o;
			double[] followuptc;
			switch(mr)
			{
			case add:
				followuptc=new double[initialtc.length];
				Random r=new Random();
				double k=r.nextDouble()*10+1;
				for(int i=0;i<initialtc.length;i++)
				{
					followuptc[i]=initialtc[i]+k;
				}
				return followuptc;
			case mul:
				followuptc=new double[initialtc.length];
				Random r2=new Random();
				int k2=r2.nextInt(10)+1;
				for(int i=0;i<initialtc.length;i++)
				{
					followuptc[i]=initialtc[i]*k2;
				}
				return followuptc;			
			case per:
				followuptc=new double[initialtc.length];
				System.arraycopy(initialtc, 0, followuptc, 0, initialtc.length);
				Random rnd = new Random();
			    for (int i = followuptc.length - 1; i > 0; i--)
			    {
			      int index = rnd.nextInt(i + 1);
			      // Simple swap
			      double a = followuptc[index];
			      followuptc[index] = followuptc[i];
			      followuptc[i] = a;
			    }
				return followuptc;
			case inc:
				followuptc=new double[initialtc.length+1];
				for(int i=0;i<initialtc.length;i++)
				{
					followuptc[i]=initialtc[i];
				}
				Random r3=new Random();
				followuptc[followuptc.length-1]=r3.nextDouble()*10+1;
				return followuptc;
			case inv:
				followuptc=new double[initialtc.length];
				for(int i=0;i<initialtc.length;i++)
				{
					followuptc[i]=1/initialtc[i];
				}
				return followuptc;
			case exc:
				followuptc=new double[initialtc.length-1];
				for(int i=0;i<followuptc.length;i++)
				{
					followuptc[i]=initialtc[i];
				}
				return followuptc;
			}
		}
		else if (o instanceof long[])
		{
				long[] initialtc=(long[])o;
				long[] followuptc;
				switch(mr)
				{
				case add:
					followuptc=new long[initialtc.length];
					Random r=new Random();
					long k=r.nextLong()+1;
					for(int i=0;i<initialtc.length;i++)
					{
						followuptc[i]=initialtc[i]+k;
					}
					return followuptc;
				case mul:
					followuptc=new long[initialtc.length];
					Random r2=new Random();
					long k2=r2.nextLong()+1;
					for(int i=0;i<initialtc.length;i++)
					{
						followuptc[i]=initialtc[i]*k2;
					}
					return followuptc;			
				case per:
					followuptc=new long[initialtc.length];
					System.arraycopy(initialtc, 0, followuptc, 0, initialtc.length);
					Random rnd = new Random();
				    for (int i = followuptc.length - 1; i > 0; i--)
				    {
				      int index = rnd.nextInt(i + 1);
				      // Simple swap
				      long a = followuptc[index];
				      followuptc[index] = followuptc[i];
				      followuptc[i] = a;
				    }
					return followuptc;
				case inc:
					followuptc=new long[initialtc.length+1];
					for(int i=0;i<initialtc.length;i++)
					{
						followuptc[i]=initialtc[i];
					}
					Random r3=new Random();
					followuptc[followuptc.length-1]=r3.nextLong()+1;
					return followuptc;
				case inv:
					followuptc=new long[initialtc.length];
					for(int i=0;i<initialtc.length;i++)
					{
						followuptc[i]=1/initialtc[i];
					}
					return followuptc;
				case exc:
					followuptc=new long[initialtc.length-1];
					for(int i=0;i<followuptc.length;i++)
					{
						followuptc[i]=initialtc[i];
					}
					return followuptc;
				}
		}
		else if (o instanceof boolean[])
		{
			boolean[] initialtc=(boolean[])o;
			boolean[] followuptc;
			switch(mr)
			{
				case per:
					followuptc=new boolean[initialtc.length];
					System.arraycopy(initialtc, 0, followuptc, 0, initialtc.length);
					Random rnd = new Random();
				    for (int i = followuptc.length - 1; i > 0; i--)
				    {
				      int index = rnd.nextInt(i + 1);
				      // Simple swap
				      boolean a = followuptc[index];
				      followuptc[index] = followuptc[i];
				      followuptc[i] = a;
				    }
					return followuptc;
				case inc:
					followuptc=new boolean[initialtc.length+1];
					for(int i=0;i<initialtc.length;i++)
					{
						followuptc[i]=initialtc[i];
					}
					Random r3=new Random();
					followuptc[followuptc.length-1]=r3.nextBoolean();
					return followuptc;
				case inv:
					followuptc=new boolean[initialtc.length];
					for(int i=0;i<initialtc.length;i++)
					{
						followuptc[i]=!initialtc[i];
					}
					return followuptc;
				case exc:
					followuptc=new boolean[initialtc.length-1];
					for(int i=0;i<followuptc.length;i++)
					{
						followuptc[i]=initialtc[i];
					}
					return followuptc;
				default:
					followuptc=initialtc;
			}
					
		}
		else if (o instanceof Double)
		{
				double initialtc=(Double)o;
				double followuptc;
				switch(mr)
				{
				case add:
					Random r=new Random();
					double k=r.nextDouble()*1000;
					followuptc=initialtc+k;
					return followuptc;
				case mul:
					Random r2=new Random();
					int k2=r2.nextInt(1000)+1;
					followuptc=initialtc*k2;
					return followuptc;			
				case inv:
					followuptc=1/initialtc;
					return followuptc;
				}
		}
		
		
		return null;
		
	}
	
	public static int checkResult(Object initResult, Object followResult)
	{
		if(checkEqual(initResult,followResult)==1)
			return 0;
		else if(checkGreaterThan(initResult,followResult)==1)
			return 1;
		else if(checkLessThan(initResult,followResult)==1)
			return -1;
		else if(checkEqual(initResult,followResult)==-1||checkGreaterThan(initResult,followResult)==-1||checkLessThan(initResult,followResult)==-1)
			return -5;
		else 
			System.out.println("cannot determine the op relation");
			return -2;
		
	}
	
	public static int checkEqual(Object initResult, Object followResult)
	{
		int check=0;
		if (initResult instanceof int[] && followResult instanceof int[] )
		{
			int[] initR=(int[])initResult;
			int[] followR=(int[])followResult;
			if(initR.length!=followR.length)
				return 0;
			else
			{
				check=1;
				for(int i=0;i<initR.length;i++)
				{
					if(followR[i]!=initR[i])
						check=0;
				}
			}
			
		}
		else if (initResult instanceof double[] && followResult instanceof double[] )
		{
			double[] initR=(double[])initResult;
			double[] followR=(double[])followResult;
			if(initR.length!=followR.length)
				return 0;
			else
			{
				check=1;
				for(int i=0;i<initR.length;i++)
				{
					if(Double.isNaN(initR[i])||Double.isNaN(followR[i]))
						return -1;
					if(doubleCompare(initR[i],followR[i])!=0)
						check=0;
				}
			}
			
		}
		else if (initResult instanceof boolean[] && followResult instanceof  boolean[] )
		{
			boolean[] initR=( boolean[])initResult;
			boolean[] followR=( boolean[])followResult;
			if(initR.length!=followR.length)
				return 0;
			else
			{
				check=1;
				for(int i=0;i<initR.length;i++)
				{
					if(initR[i]!=followR[i])
						check=0;
				}
			}
			
		}
		
		else if (initResult instanceof Double && followResult instanceof Double )
		{
			double initR=(Double)initResult;
			double followR=(Double)followResult;
			//System.out.println("init:"+initR);
			//System.out.println("follow:"+followR);
			if(Double.isNaN(initR) ||Double.isNaN(followR))
				//System.out.println("**********Nan found");
				return -1;
			check=1;
			if(doubleCompare(initR, followR)!=0)
				check=0;
		}
		else if (initResult instanceof Integer && followResult instanceof Integer )
		{
			int initR=(Integer)initResult;
			int followR=(Integer)followResult;
			check=1;
			if(followR!=initR)
				check=0;
		}
		else if (initResult instanceof Boolean && followResult instanceof Boolean )
		{
			boolean initR=(Boolean)initResult;
			boolean followR=(Boolean)followResult;
			check=1;
			if(followR!=initR)
				check=0;
		}
		return check;
		
	}
	public static int checkGreaterThan(Object initResult, Object followResult)
	{
		int check=0;
		if (initResult instanceof int[] && followResult instanceof int[] )
		{
			int[] initR=(int[])initResult;
			int[] followR=(int[])followResult;
			if(initR.length!=followR.length)
				return 0;
			else
			{
				check=1;
				for(int i=0;i<initR.length;i++)
				{
					if(followR[i]<initR[i])
						check=0;
				}
			}
			
		}
		else if (initResult instanceof double[] && followResult instanceof double[] )
		{
			double[] initR=(double[])initResult;
			double[] followR=(double[])followResult;
			if(initR.length!=followR.length)
				return 0;
			else
			{
				check=1;
				for(int i=0;i<initR.length;i++)
				{
					if(Double.isNaN(initR[i])||Double.isNaN(followR[i]))
							return -1;
					if(doubleCompare(initR[i],followR[i])<0)
						check=0;
				}
			}
			
		}
		
		else if (initResult instanceof Double && followResult instanceof Double )
		{
			double initR=(Double)initResult;
			double followR=(Double)followResult;
			check=1;
			if(Double.isNaN(initR)||Double.isNaN(followR))
				return -1;
			if(doubleCompare(initR,followR)<0)
				check=0;
		}
		else if (initResult instanceof Integer && followResult instanceof Integer )
		{
			int initR=(Integer)initResult;
			int followR=(Integer)followResult;
			check=1;
			if(followR<initR)
				check=0;
		}
		else if (initResult instanceof Boolean && followResult instanceof Boolean )
		{
			check=0;
		}
		return check;
		
	}
	
	public static int checkLessThan(Object initResult, Object followResult)
	{
		int check=0;
		if (initResult instanceof int[] && followResult instanceof int[] )
		{
			int[] initR=(int[])initResult;
			int[] followR=(int[])followResult;
			if(initR.length!=followR.length)
				return 0;
			else
			{
				check=1;
				for(int i=0;i<initR.length;i++)
				{
					if(followR[i]>initR[i])
						check=0;
				}
			}
			
		}
		else if (initResult instanceof double[] && followResult instanceof double[] )
		{
			double[] initR=(double[])initResult;
			double[] followR=(double[])followResult;
			if(initR.length!=followR.length)
				return 0;
			else
			{
				check=1;
				for(int i=0;i<initR.length;i++)
				{
					if(Double.isNaN(initR[i])||Double.isNaN(followR[i]))
						return -1;
					if(doubleCompare(initR[i],followR[i])>0)
						check=0;
				}
			}
			
		}
		
		else if (initResult instanceof Double && followResult instanceof Double )
		{
			double initR=(Double)initResult;
			double followR=(Double)followResult;
			check=1;
			if(Double.isNaN(initR)||Double.isNaN(followR))
				return -1;
			if(doubleCompare(initR,followR)>0)
				check=0;
		}
		else if (initResult instanceof Integer && followResult instanceof Integer )
		{
			int initR=(Integer)initResult;
			int followR=(Integer)followResult;
			check=1;
			if(followR>initR)
				check=0;
		}
		else if (initResult instanceof Boolean && followResult instanceof Boolean )
		{
			check=0;
		}
		return check;
		
	}

	
	public static int doubleCompare(double init,double follow)
	{
		double tol=Math.abs(follow-init);
		if(tol<0.0000001)
			return 0;
		else if(tol>=0.0000001 && follow-init>0)
			return 1;
		else 
			return -1;
	}
	
	
}


