package commonMath;

import commonTool.ArrayTool;

/**
 * 计算常见离散型概率变量:期望、方差、协方差、相关系数
 * @author JHG
 *
 */
public class CommonProbability {
	
	/**
	 * 计算一组数据的期望(expected value)
	 * @param arr double类型一维数组
	 * @return
	 */
	public static double getExpectedValue(double[] arr){
		ArrayTool at = new ArrayTool();
		double[] frequencyP = at.getEachFrequencyP(arr);
		double[] arr2 = at.removedDuplicate(arr);
		double[] frequencyP2 = new double[arr2.length];
		for(int i = 0; i < arr.length; i ++){
			for(int j = 0; j < arr2.length; j ++){
				if(arr[i] == arr2[j]){
					frequencyP2[j] = frequencyP[i];
				}
			}
		}
		double expectedValue = 0.0;
		for(int i = 0; i < arr2.length; i ++){
			expectedValue += (arr2[i] * frequencyP2[i]);
		}
		return expectedValue;
	}
	
	/**
	 * 计算一组数据的方差(variance/deviation Var)
	 * @param arr double类型一维数组
	 * @return
	 */
	public static double getVariance(double[] arr){
		double[] arr2 = new double[arr.length];
		for(int i = 0; i < arr.length; i ++){
			arr2[i] = Math.pow(arr[i], 2);
		}
		double expectedValue1 = CommonProbability.getExpectedValue(arr2);
		double expectedValue2 = CommonProbability.getExpectedValue(arr);
		return (expectedValue1 - (Math.pow(expectedValue2, 2)));
	}
	
	/**
	 * 计算两组数据的协方差（covariance)
	 * @param arrX double类型的一组数据
	 * @param arrY double类型的一组数据
	 * @return
	 */
	public double getCovariance(double[] arrX, double[] arrY){
		double[] arrXY = new double[arrX.length];
		for(int i = 0; i < arrX.length; i ++){
			arrXY[i] = arrX[i] * arrY[i];
		}
		double expectedValueXY = CommonProbability.getExpectedValue(arrXY);
		double expectedValueX = CommonProbability.getExpectedValue(arrX);
		double expectedValueY = CommonProbability.getExpectedValue(arrY);
		return (expectedValueXY - expectedValueX * expectedValueY);
	}
	
	/**
	 * 计算两组数据的相关系数又称线性相关系数、简单相关系数(correlation coefficient)
	 * @param arrX double类型的一组数据
	 * @param arrY double类型的一组数据
	 * @return
	 */
	public static double getCorrelationCoefficient(double[] arrX, double[] arrY){
		CommonProbability cp = new CommonProbability();
		double covariance = cp.getCovariance(arrX, arrY);
		double varianceX = cp.getVariance(arrX);
		double varianceY = cp.getVariance(arrY);
		return covariance / (Math.sqrt(varianceX * varianceY));
	}
	/**计算标准差
	 *
	 * @param arr*/
	/*public static double getStandardDeviation(double[][] arr){
		double[] arr2 = new double[arr.length];
		for(int i = 0; i < arr.length; i ++){
			arr2[i] = Math.pow(arr[i], 2);
		}
		double expectedValue1 = CommonProbability.getExpectedValue(arr2);
		double expectedValue2 = CommonProbability.getExpectedValue(arr);
		return Math.sqrt(expectedValue1 - (Math.pow(expectedValue2, 2)));
	}*/

}
