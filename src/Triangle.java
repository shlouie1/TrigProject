public class Triangle {
	protected double sideALen;
	protected double sideBLen;
	protected double sideCLen;
	protected double angleA;
	protected double angleB;
	protected double angleC;

	enum LawOfSinesCases {
		AAS, ASA, SSA;
	}

	enum lawOfCosinesCases {
		SSS, SAS
	}


	public Triangle(double sideALen, double sideBLen, double sideCLen,
					double angleA, double angleB, double angleC) 
	{
		setTriangleAngles(angleA, angleB, angleC);
		setTriangleSides(sideALen, sideBLen, sideCLen);
	}

	public void setTriangleAngles (double angleA, double angleB, double angleC) {
		this.angleA = angleA;
		this.angleB = angleB;
		this.angleC = angleC;
	}

	public void setTriangleSides (double sideALen, double sideBLen, double sideCLen) {
		this.sideALen = sideALen;
		this.sideBLen = sideBLen;
		this.sideCLen = sideCLen;
	}
	
}