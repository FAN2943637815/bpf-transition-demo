package commonTool;

import java.util.Vector;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

/**
 * 将数组中的数据存入Vector中
 * @author JHG
 * @version v1.0
 */
public class ArrayToVector {
	
	/**
	 * 将Object类型数组存入Vector中
	 * @param arr 一维Object类型数组
	 * @return
	 */
	public static Vector convert(Object[] arr){
		if(arr == null){
			return null;
		}
		Vector vector = new Vector();
		for(int i = 0; i < arr.length; i ++){
			vector.addElement(arr[i]);
		}
		return vector;
	}	
	
	/**
	 * 将string、int、long、float、double类型的一维数组存入Vector中
	 * @param arr 一维字符串数组
	 * @return
	 */
	public static Vector convert(String[] arr){
		if(arr == null){
			return null;
		}
		Vector vector = new Vector();
		for(int i = 0; i < arr.length; i ++){
			vector.addElement(arr[i]);
		}
		return vector;
	}
	public static Vector convert(int[] arr){
		if(arr == null){
			return null;
		}
		Vector vector = new Vector();
		for(int i = 0; i < arr.length; i ++){
			vector.addElement(arr[i]);
		}
		return vector;
	}
	public static Vector convert(long[] arr){
		if(arr == null){
			return null;
		}
		Vector vector = new Vector();
		for(int i = 0; i < arr.length; i ++){
			vector.addElement(arr[i]);
		}
		return vector;
	}
	public static Vector convert(float[] arr){
		if(arr == null){
			return null;
		}
		Vector vector = new Vector();
		for(int i = 0; i < arr.length; i ++){
			vector.addElement(arr[i]);
		}
		return vector;
	}
	public static Vector convert(double[] arr){
		if(arr == null){
			return null;
		}
		Vector vector = new Vector();
		for(int i = 0; i < arr.length; i ++){
			vector.addElement(arr[i]);
		}
		return vector;
	}
}
