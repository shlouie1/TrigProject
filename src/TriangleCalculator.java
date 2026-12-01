import java.lang.Math;

public class TriangleCalculator extends Triangle {
	Triangle triangle;
	protected double sideALen;
	protected double sideBLen;
	protected double sideCLen;
	protected double angleA;
	protected double angleB;
	protected double angleC;
	
	public static void setTriangle(Triangle triangle) {
		double sideALen = triangle.sideALen;
		double sideBLen = triangle.sideBLen; 
		double sideCLen = triangle.sideCLen;
		double angleA = triangle.angleA;
		double angleB = triangle.angleB; 
		double angleC = triangle.angleC;
	}

	public enum PossibleCases {
		AAS, ASA, SSA, SSS, SAS;


		static PossibleCases getCase(Triangle triangle) throws ImpossibleTriangle {
			setTriangle(triangle);

			if ((angleA != 0 && angleB != 0) && (sideALen != 0 || sideBLen != 0)) {
			 	return AAS;
			}
			else if ((angleA != 0 && angleC != 0) && (sideALen != 0 || sideCLen != 0)) {
			 	return AAS;
			} 	
			else if ((angleB != 0 && angleC != 0) && (sideBLen != 0 || sideCLen != 0)) {
			 	return AAS;
			}

			else if ((angleB != 0 && angleC != 0) && (sideALen != 0)) {
			 	return ASA;
			}	
			else if ((angleA != 0 && angleC != 0) && (sideBLen != 0)) {
			 	return ASA;
			}	
			else if ((angleA != 0 && angleB != 0) && (sideCLen != 0)) {
			 	return ASA;
			}	
			
			else if ((sideALen != 0 && sideBLen != 0) && (angleA != 0 || angleB != 0 || angleC != 0)) {
				return SSA;
			}
			else if ((sideALen != 0 && sideCLen != 0) && (angleA != 0 || angleB != 0 || angleC != 0)) {
				return SSA;
			}		
			else if ((sideBLen != 0 && sideCLen != 0) && (angleA != 0 || angleB != 0 || angleC != 0)) {
				return SSA;
			}

			else if ((sideALen != 0 && sideBLen != 0 && sideCLen != 0) && (angleA == 0 && angleB == 0 && angleC == 0)) {
				return SSS;
			}

			else if ((sideALen != 0 && sideBLen != 0) && (angleC != 0)) {
				return SAS;
			}
			else if ((sideALen != 0 && sideCLen != 0) && (angleB != 0)) {
				return SAS;
			}
			else if ((sideBLen != 0 && sideCLen != 0) && (angleA != 0)) {
				return SAS;
			}
			else {
				throw new ImpossibleTriangle("Triangle isn't possible to solve or cannot exist!");
			}
		}
	}

	public static PossibleCases getCase (Triangle triangle) throws ImpossibleTriangle {

		return PossibleCases.getCase(triangle);
	}

	public static void finishTriangle () {} 
}