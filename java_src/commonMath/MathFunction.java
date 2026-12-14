package commonMath;

/**
 * 奇偶数判断、
 * @author JHG
 * @version v1.0
 */
public class MathFunction {
	
	/**
	 * 判断一个整数是偶数还是奇数。奇数返回(odd number)、偶数返回(even number)。
	 * @param number 任意一个整数
	 * @return 奇数：odd number，偶数：even number
	 */
	public String judgeOdd_Even(int number){
		String result = "odd number";
		if(number % 2 == 0){
			result = "even number";
		}
		return result;
	}
		
}
