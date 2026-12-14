package commonMath;

public class LeastSquaresFitMethod {
	
	
	/**
	 * 这是一个工具类，该类中有用普通最小二乘法求解y = a * x + b中a, b值的方法
	 */
	public LeastSquaresFitMethod(){ }
	
	/**
	 * 功能：获取自变量前的参数a值
	 * @param arr1
	 * 		double类型的一维数组，由自变量X(x1,x2,x3,...,xk)序列组成
	 * @param arr2
	 * 		double类型的一维数组，由因变量Y(y1,y2,y3,...,yk)序列组成
	 * @return
	 * 		double类型的数据，表示所求参数a的值
	 */
	public double geta(double[] arr1, double[] arr2){
		int n = arr1.length;
		double sum1 = 0.0;
		for(double d : arr1){
			sum1 += d;
		}
		double sum2 = 0.0;
		for(int i = 0; i < n; i ++){
			sum2 += arr2[i];
		}
		double sum3 = 0.0;
		for(double d : arr1){
			sum3 += d * d;
		}
		double sum4 = 0.0;
		for(int i = 0; i < n; i ++){
			sum4 += arr1[i] * arr2[i];
		}
		double fenZi = sum1 * sum2 - n * sum4;
		double fenMu = sum1 * sum1 - n * sum3;
		return fenZi / fenMu;
	}
	
	/**
	 * 功能：获取自变量后的常量b值
	 * @param arr1
	 * 		double类型的一维数组，由自变量X(x1,x2,x3,...,xk)序列组成
	 * @param arr2
	 * 		double类型的一维数组，由因变量Y(y1,y2,y3,...,yk)序列组成
	 * @return
	 * 		double类型的数据，表示所求参数b的值
	 */
	public double getb(double[] arr1, double[] arr2){
		int n = arr1.length;
		double sum1 = 0.0;
		for(double d : arr1){
			sum1 += d;
		}
		double sum2 = 0.0;
		for(int i = 0; i < n; i ++){
			sum2 += arr2[i];
		}
		double sum3 = 0.0;
		for(double d : arr1){
			sum3 += d * d;
		}
		double sum4 = 0.0;
		for(int i = 0; i < n; i ++){
			sum4 += arr1[i] * arr2[i];
		}
		double fenZi = sum1 * sum4 - sum2 * sum3;
		double fenMu = sum1 * sum1 - n * sum3;
		return fenZi / fenMu;
	}	
}
