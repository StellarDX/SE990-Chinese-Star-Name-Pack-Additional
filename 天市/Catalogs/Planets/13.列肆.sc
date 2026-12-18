// Object * 21 Oph  ---  Double or Multiple Star  ---  OID=@2652098   (@@51976,4)  ---  coobox=17930 
// Object types: Near-IR Source (λ < 3 µm),Double or Multiple Star,Star,UV-emission Source 
Star "21 Oph A"
{
	DateUpdated     "2026-12-18"
	ParentBody      "21 Oph"
	Class           "A0V"
	AbsMagn         0.15681598088313134 // -0.1005
	MassSol         2.97
	RadSol          1.565
	LumBol          125.91018337606387 // 计算的值
	Teff            15456 // Gaia DR4
	FeH             -0.921
	Age             0.05623413251903491 // log(Age) = 7.75

	BinaryOrbit
	{
		Separation      76.06404604806835 // 0.00018807891830477347 deg
	}
}

// Gaia列出了距离主星0.677084105897184492毫秒的位置有一个7等左右恒星，特征与其他星表列出的“21 Oph B”大部分一致。
// 但Gaia测得这个恒星的视差6.905568093354381与主星少了近2毫秒，可能是光学伴星？
Star "Gaia DR4 4384585813020344704"
{
	ParentBody      "21 Oph"
	Class           "A4III-IV?"
	AppMagn         7.26
	AbsMagn         1.4309970602361113 // -0.025
	MassSol         1.075
	RadSol          4.25
	LumBol          73.81749956809702 // 计算的值
	Teff            8207 // Gaia DR4
	FeH             -0.841
	Age             5.308844442309879 // log(Age) = 9.725
}