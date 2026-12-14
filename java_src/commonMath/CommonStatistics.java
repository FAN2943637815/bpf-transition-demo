package commonMath;

import commonTool.ArrayTool;

/**
 * 常用统计量：算术平均数(Arithmetic Mean)、加权平均数(Weighted Mean)、中位数(median)、
 * 众数(mode)、极差(全距)(Range)、方差(variance)、自由度(degree of freedom)、
 * 标准差(standard deviation)、离差系数Cv(variation coefficient)、
 * 偏态系数Cs(deviation coefficient)
 * @author JHG
 * @version v1.0
 */
public class CommonStatistics {
	
	/**
	 * 计算一组数据的算术平均数(简称均值),表示各观测值相对集中较多的中心位置
	 * @param arr double类型一维数组
	 * @return
	 */
	public static double getArithmeticMean(double[] arr){
		double sum = ArrayTool.getSumElement(arr);
		return sum / arr.length;
	}
	/**
	 * 计算一组数据的算术平均数(简称均值),表示各观测值相对集中较多的中心位置
	 * @param arr int类型一维数组
	 * @return
	 */
	public static double getArithmeticMean(int[] arr){
		double sum = ArrayTool.getSumElement(arr);
		return sum / arr.length;
	}
	
	/**
	 * 加权平均数:不同比重数据的平均数
	 * @param arr double类型的一维数组
	 * @param weight 权重
	 * @return
	 */
	public double getWeightedMean(double[] arr, double[] weight){
		double[] arr2 = new double[arr.length];
		for(int i = 0; i < arr.length; i ++){
			arr2[i] = arr[i] * weight[i];
		}
		double sum1 = ArrayTool.getSumElement(arr2);
		double sum2 = ArrayTool.getSumElement(weight);
		return sum1 / sum2;
	}
	
	/**
	 * 加权平均数:不同比重数据的平均数
	 * @param arr double类型的一维数组
	 * @param weight 权重
	 * @return
	 */
	public double getWeightedMean(int[] arr, double[] weight){
		double[] arr2 = new double[arr.length];
		for(int i = 0; i < arr.length; i ++){
			arr2[i] = arr[i] * weight[i];
		}
		double sum1 = ArrayTool.getSumElement(arr2);
		double sum2 = ArrayTool.getSumElement(weight);
		return sum1 / sum2;
	}
	
	
	
	/**
	 * 中位数(median)：将一组数据从大到小排序后，居于中间位置的数
	 * @param arr double类型一维数组
	 * @return double类型
	 */
	public double getMedian(double[] arr){
		int length = arr.length;
		double[] arr2 = ArrayTool.getLargeToSmall(arr);
		MathFunction mf = new MathFunction();
		String result = mf.judgeOdd_Even(length);
		if(result.equals("odd number")){
			return (arr2[(length - 1) / 2]);
		}else {
			return ((arr2[length / 2 - 1] + arr2[(length / 2)]) / 2);
		}
	}
	
	/**
	 * 众数(mode):一组数据中出现频数最多的数据
	 * @param arr double类型一维数组
	 * @return
	 */
	public double getMode(double[] arr){
		int[] frequency = new int[arr.length];
		for(int i = 0; i < arr.length; i ++){
			int n = 0;
			for(int j = 0; j < arr.length; j ++){
				if(arr[i] == arr[j]){
					n ++;
					frequency[i] = n;
				}
			}
		}
		int maxIndex = ArrayTool.getMaxIndex(frequency);
		return arr[maxIndex];	
	}
	/**
	 * 众数(mode):一组数据中出现频数最多的数据
	 * @param arr double类型一维数组
	 * @return
	 */
	public int getMode(int[] arr){
		int[] frequency = new int[arr.length];
		for(int i = 0; i < arr.length; i ++){
			int n = 0;
			for(int j = 0; j < arr.length; j ++){
				if(arr[i] == arr[j]){
					n ++;
					frequency[i] = n;
				}
			}
		}
		int maxIndex = ArrayTool.getMaxIndex(frequency);
		return arr[maxIndex];	
	}
	
	/**
	 * 极差(全距)(range):一组数据的最大值与最小值之差
	 * @param arr double类型一维数组
	 * @return
	 */
	public double getRange(double[] arr){
		double max = ArrayTool.getMax(arr);
		double min = ArrayTool.getMin(arr);
		return (max - min);
	}
	
	/**
	 * 方差(variance):计算一组数据的样本方差。当样本容量n不大于30时，除以n-1，当n大于30时，除以n。
	 * @param arr double类型一维数组
	 * @return
	 */
	public static double getVariance(double[] arr){
		double mean =getArithmeticMean(arr);//均值
		double sum = 0.0;
		for(int i = 0; i < arr.length; i ++){
			sum += Math.pow(arr[i] - mean, 2);
		}
		if(arr.length <= 30){
			return (sum / (arr.length - 1));
		}else {
			return (sum / arr.length);
		}
	}
	
	/**
	 * 自由度(degree of freedom):样本有n个观测值，其中能自由变化的数据个数为n-1。
	 * @param arr double类型一维数组
	 * @return
	 */
	public int getDegreeOfFreedom(double[] arr){
		return (arr.length - 1);
	}
	
	/**
	 * 标准差(standard deviation):样本方差的算术平方根。
	 * @param arr double类型一维数组
	 * @return
	 */
	public static double getStandardDeviation(double[] arr){
		return Math.sqrt(getVariance(arr));
	}
	
	/**
	 * 离差系数又称变差系数(variation coefficient，简称Cv):反应频率密度分布曲线的平均情况和离散程度。
	 * @param arr double类型一维数组
	 * @return
	 */
	public static double getVariationCoefficient(double[] arr){
		return ((getStandardDeviation(arr) / getArithmeticMean(arr)));
	}
	
	/**
	 * 偏态系数又称偏差系数(deviation coefficient，简称Cs):反应随机系列分配不对称程度。
	 * 偏态系数绝对值越大，偏斜越严重：Cs＞0，正偏；Cs<0，负偏。
	 * @param arr double类型一维数组
	 * @return
	 */
	public static double getDeviationCoefficient(double[] arr){
		double mean = getArithmeticMean(arr);
		double Cv = getVariationCoefficient(arr);
		double numerator = 0.0;//分子
		for(int i = 0; i < arr.length; i ++){
			numerator += Math.pow((arr[i] - mean), 3);
		}
		double denominator = (arr.length) * (Math.pow(mean, 3) *
				(Math.pow(Cv, 3)));//分母
		return (numerator / denominator);
	}
}
