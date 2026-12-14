package commonTool;

import java.util.Arrays;
import java.util.Vector;

/**
 * 针对数组的一些常用操作:排序(小到大、大到小)，最大、最小值及其对应的索引，数组中元素是否唯一，
 * 按原顺序剔除重复数据，数组中所有元素的总和，数组中各个数据出现的频数及频率p。
 * @author JHG
 * @version v1.0
 */
public class ArrayTool {
	
	/**
	 * 在不改变原数组中元素顺序下，对此数组中的元素从小到大进行排序，并返回排序后的新数组
	 * @param arr 原数组
	 * @return 新数组
	 */
	public static double[] getSmallToLarge(double[] arr){
		double[] arr2 = Arrays.copyOf(arr, arr.length);
		Arrays.sort(arr2);
		return arr2;
	}
	public static int[] getSmallToLarge(int[] arr){
		int[] arr2 = Arrays.copyOf(arr, arr.length);
		Arrays.sort(arr2);
		return arr2;
	}
	
	/**
	 * 在不改变原数组中元素顺序下，对此数组中的元素从大到小进行排序，并返回排序后的新数组
	 * @param arr 原数组
	 * @return 新数组
	 */
	public static double[] getLargeToSmall(double[] arr){
		double[] arr2 = getSmallToLarge(arr);
		double[] arr3 = new double[arr.length];
		for(int i = 0; i < arr.length; i ++){
			arr3[i] = arr2[arr.length - i - 1];
		}
		return arr3;
	}
	public static int[] getLargeToSmall(int[] arr){
		int[] arr2 = getSmallToLarge(arr);
		int[] arr3 = new int[arr.length];
		for(int i = 0; i < arr.length; i ++){
			arr3[i] = arr2[arr.length - i - 1];
		}
		return arr3;
	}
	
	/**
	 * 在不改变原数组中元素顺序下，返回此数组中的最大值。
	 * @param arr 原数组
	 * @return 
	 */
	public static double getMax(double[] arr){
		double[] arr2 = Arrays.copyOf(arr, arr.length);
		Arrays.sort(arr2);
		return arr2[arr.length - 1];
	}	
	public static int getMax(int[] arr){
		int[] arr2 = Arrays.copyOf(arr, arr.length);
		Arrays.sort(arr2);
		return arr2[arr.length - 1];
	}
	
	/**
	 * 在不改变原数组中元素顺序下，返回此数组中最大值对应的索引。
	 * 若最大值不止一个，则返回数组中最大值第一次出现时对应的索引。
	 * @param arr 原数组
	 * @return
	 */
	public static int getMaxIndex(double[] arr){
		double maximalValue = getMax(arr);
		int indexMax = 0;
		for(int i = 0; i < arr.length; i ++){
			if(arr[i] == maximalValue){
				indexMax = i;
				break;
			}
		}
		return indexMax;
	}
	public static int getMaxIndex(int[] arr){
		int maximalValue = getMax(arr);
		int indexMax = 0;
		for(int i = 0; i < arr.length; i ++){
			if(arr[i] == maximalValue){
				indexMax = i;
				break;
			}
		}
		return indexMax;
	}
	
	/**
	 * 在不改变原数组中元素顺序下，返回此数组中的最小值。
	 * @param arr 原数组
	 * @return
	 */
	public static double getMin(double[] arr){
		double[] arr2 = Arrays.copyOf(arr, arr.length);
		Arrays.sort(arr2);
		return arr2[0];
	}
	public static int getMin(int[] arr){
		int[] arr2 = Arrays.copyOf(arr, arr.length);
		Arrays.sort(arr2);
		return arr2[0];
	}

	/**
	 * 在不改变原数组中元素顺序下，返回此数组中最小值对应的索引。
	 * 若最小值不止一个，则返回数组中最小值第一次出现时对应的索引。
	 * @param arr 原数组
	 * @return
	 */
	public static int getMinIndex(double[] arr){
		double minimumValue = getMin(arr);
		int indexMin = 0;
		for(int i = 0; i < arr.length; i ++){
			if(arr[i] == minimumValue){
				indexMin = i;
				break;
			}
		}
		return indexMin;
	}
	public static int getMinIndex(int[] arr){
		int minimumValue = getMin(arr);
		int indexMin = 0;
		for(int i = 0; i < arr.length; i ++){
			if(arr[i] == minimumValue){
				indexMin = i;
				break;
			}
		}
		return indexMin;
	}
	
	/**
	 * 在不改变原数组中元素顺序下，返回此数组中的第二小值。
	 * 默认此数组中最少有两个不同的数
	 * @param arr 原数组
	 * @return
	 */
	public static double getTwoMin(double[] arr){
		double[] arr2 = Arrays.copyOf(arr, arr.length);
		double[] arr3 = removedDuplicate(arr2);//去除重复的数
		Arrays.sort(arr3);//排序
		return arr3[1];
	}
	public static double getTwoMin(int[] arr){
		int[] arr2 = Arrays.copyOf(arr, arr.length);
		int[] arr3 = removedDuplicate(arr2);//去除重复的数
		Arrays.sort(arr3);//排序
		return arr3[1];
	}
	
	/**
	 * 在不改变原数组中元素顺序下，判断此数组中是否存在重复元素。
	 * @param arr 原数组
	 * @return true存在重复，false不存在重复
	 */
	public static boolean judgedRepetition(double[] arr){
		boolean judge = false;
		double[] arr2 = Arrays.copyOf(arr, arr.length);
		Arrays.sort(arr2);
		for(int i = 0; i < arr2.length - 1; i ++){
			if(arr2[i] == arr2[i + 1]){
				judge = true;
				break;
			}
		}
		return judge;
	}
	public static boolean judgedRepetition(int[] arr){
		boolean judge = false;
		int[] arr2 = Arrays.copyOf(arr, arr.length);
		Arrays.sort(arr2);
		for(int i = 0; i < arr2.length - 1; i ++){
			if(arr2[i] == arr2[i + 1]){
				judge = true;
				break;
			}
		}
		return judge;
	}

	/**
	 * 在不改变原始数组中元素顺序下，去除后面重复的数据
	 * @param arr 原数组
	 * @return 不含重复元素的新数组
	 */
	public static double[] removedDuplicate(double[] arr){
		Vector vec = new Vector();
		ArrayTool at = new ArrayTool();
		VectorToArray vta = new VectorToArray();
		for(int i = 0; i < arr.length; i ++){
			vec.add(arr[i]);
			double[] arr2 = vta.getDoubleArr(vec);
			boolean judge = at.judgedRepetition(arr2);
			if(judge){
				vec.removeElementAt(arr2.length - 1);
			}
		}
		double[] arr3 = vta.getDoubleArr(vec);
		return arr3;
	}
	public static int[] removedDuplicate(int[] arr){
		Vector vec = new Vector();
		ArrayTool at = new ArrayTool();
		VectorToArray vta = new VectorToArray();
		for(int i = 0; i < arr.length; i ++){
			vec.add(arr[i]);
			int[] arr2 = vta.getIntArr(vec);
			boolean judge = at.judgedRepetition(arr2);
			if(judge){
				vec.removeElementAt(arr2.length - 1);
			}
		}
		int[] arr3 = vta.getIntArr(vec);
		return arr3;
	}
	
	/**
	 * 数组中所有元素的总和
	 * @param arr double类型一维数组
	 * @return 
	 */
	public static double getSumElement(double[] arr){
		double sum = 0.0;
		for(int i = 0; i < arr.length; i ++){
			sum += arr[i];
		}
		return sum;
	}
	public static int getSumElement(int[] arr){
		int sum = 0;
		for(int i = 0; i < arr.length; i ++){
			sum += arr[i];
		}
		return sum;
	}
	

	/**
	 * 计算一组数据中各个数据在这一组数据内出现的频数
	 * @param arr double类型一维数组
	 * @return
	 */
	public int[] getEachFrequency(double[] arr){
		int[] frequency = new int[arr.length];
		for(int i = 0; i < arr.length; i ++){
			int n = 0;
			for(int j = 0; j < arr.length; j ++){
				if(arr[i] == arr[j]){
					n ++;
				}
				frequency[i] = n;
			}
		}
		return frequency;
	}
	public int[] getEachFrequency(int[] arr){
		int[] frequency = new int[arr.length];
		for(int i = 0; i < arr.length; i ++){
			int n = 0;
			for(int j = 0; j < arr.length; j ++){
				if(arr[i] == arr[j]){
					n ++;
				}
				frequency[i] = n;
			}
		}
		return frequency;
	}
	
	/**
	 * 计算一组数中各个数据在这一组数据内出现的频率p
	 * @param arr double类型一维数组
	 * @return
	 */
	public double[] getEachFrequencyP(double[] arr){
		int[] frequency = getEachFrequency(arr);
		double[] frequencyP = new double[arr.length];
		for(int i = 0; i < arr.length; i ++){
			frequencyP[i] = ((double)frequency[i] / arr.length);
		}
		return frequencyP;
	}
	public double[] getEachFrequencyP(int[] arr){
		int[] frequency = getEachFrequency(arr);		
		double[] frequencyP = new double[arr.length];
		for(int i = 0; i < arr.length; i ++){
			frequencyP[i] = ((double)frequency[i] / arr.length);
		}
		return frequencyP;
	}
	
	
//	public static void main(String[] args) {
//		double[] arr = {1,2,3,4,5,0,1.1,1.2,0.8,9,0,0.1,0.2,0.3,0.11,0.09};
//		System.out.println(ArrayTool.getMin2(arr));
//		for(double d : arr){
//			System.out.println(d);
//		}
//	}
	
}
