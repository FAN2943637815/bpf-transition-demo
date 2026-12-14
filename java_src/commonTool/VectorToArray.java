package commonTool;

import java.util.Vector;

/**
 * 将Vector中的数据转换为Array形式
 * @author JHG
 * @version v1.0
 */
public class VectorToArray {
	
	/**
	 * 将Vector中的元素转换为一维字符串数组
	 * @param vector
	 * @return String类型一维数组
	 */
	public static String[] getStringArr(Vector vector){
		if(vector.size() == 0){
			return null;
		}
		String[] arr = new String[vector.size()];
		for(int i = 0; i < vector.size(); i ++){
			arr[i] = (String)(vector.elementAt(i));
		}
		return arr;
	}
	
	/**
	 * 将Vector中的元素转换为一维整型数组
	 * @param vector 
	 * @return int类型一维数组
	 */
  	public static int[] getIntArr(Vector vector){
  		if(vector.size() == 0){
  			return null;
  		}
  		int[] arr = new int[vector.size()];
  		for(int i = 0; i < vector.size(); i ++){
  			arr[i] = ((Integer)(vector.elementAt(i))).intValue();
  		}
  		return arr;
  	}
  	
	/**
	 * 将Vector中的元素转换为一维长整型数组
	 * @param vector 
	 * @return long类型一维数组
	 */
  	public static long[] getLongArr(Vector vector){
  		if(vector.size() == 0){
  			return null;
  		}
  		long[] arr = new long[vector.size()];
  		for(int i = 0; i < vector.size(); i ++){
  			arr[i] = ((Long)(vector.elementAt(i))).longValue();
  		}
  		return arr;
  	}
  	
  	/**
  	 * 将Vector中的元素转换为一维单精度型数组
  	 * @param vector
  	 * @return float类型一维数组
  	 */
  	public static float[] getFloatArr(Vector vector){
  		if(vector.size() == 0){
  			return null;
  		}
  		float[] arr = new float[vector.size()];
  		for(int i = 0; i < vector.size(); i ++){
  			arr[i] = ((Float)(vector.elementAt(i))).floatValue();
  		}
  		return arr;
  	}
  	/**
  	 * 将Vector中的元素转换为一维双精度型数组
  	 * @param vector
  	 * @return double类型一维数组
  	 */
  	public static double[] getDoubleArr(Vector vector){
  		if(vector.size() == 0){
  			return null;
  		}
  		double[] arr = new double[vector.size()];
  		for(int i = 0; i < vector.size(); i ++){
  			arr[i] = ((Double)(vector.elementAt(i))).doubleValue();
  		}
  		return arr;
  	}
  
  	/**
  	 * 将Vector中的元素转换为二维双精度型数组
  	 * @param vector
  	 * @return double类型二维数组
  	 */
  	public static double[][] getDoubleArr2(Vector vector){
  		if(vector.size() == 0){
  			return null;
  		}
  		double[][] arr = new double[vector.size()][];
  		for(int i = 0; i < vector.size(); i ++){
  			arr[i] = (double[])vector.elementAt(i);
  		}
  		return arr;
  	}
  	
  	/**
  	 * 将Vector中的元素转换为一维Object型数组
  	 * @param vector
  	 * @return Object类型的一维数组
  	 */
  	public static Object[] getObject(Vector vector){
  		if(vector.size() == 0){
  			return null;
  		}
  		return vector.toArray();
  	}
}
