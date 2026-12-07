// Object * psi01 Dra A  ---  Spectroscopic Binary  ---  OID=@327915   (@@7883,3)  ---  coobox=1547 
// Object types: Spectroscopic Binary,Near-IR Source (λ < 3 µm),Double or Multiple Star,High Proper Motion Star,Star 
// NoirLab: http://www.ctio.noirlab.edu/~atokovin/stars/stars.php?cat=HIP&number=86614
Barycenter "PSI1 Dra A/GJ 9602 A/GJ 694.1 A/HIP 86614/Gaia DR3 1651268660203160448/TIC 441804568/PLX 4069/SPOCS 2955/LSPM J1741+7208/TYC 4436-1425-1/ASCC 47489/USNO-B1.0 1621-00130741/31 Dra A/ADS 10759 A/AG+72 474/BD+72 804/CCDM J17420+7209A/CSI+72 804 1/FK5 670/GC 24089/GCRV 10263/GEN# +1.00162003/HD 162003/HIC 86614/HR 6636/JP11 2897/LTT 15260/N30 3948/NLTT 45387/PMC 90-93 476/PPM 9604/ROT 2495/SAO 8890/SKY# 31977/UBV 15162/UBV M 22421/uvby98 100162003/2MASS J17415635+7208561/WDS J17419+7209A/** STF 2241A/Dziban/WEB 14603/Gaia DR2 1651268660202647296"
{
	DateUpdated     "2026-12-05"
	ParentBody      "PSI1 Dra"
	BinaryOrbit // VB6_Kis2009 STF2241AB Gr.5
	{
		Period          9677
		Epoch           3115189.608583177 // 3817.000
		Eccentricity    0.280
		Separation      705.3469845466244 // 31 asec
		AscendingNode   16.0
		ArgOfPericenter 99.0
		Inclination     55.0
		MeanAnomaly     0
	}
}

Star "PSI1 Dra Aa"
{
	DateUpdated     "2026-12-05"
	ParentBody      "PSI1 Dra A"
	Parallax        43.95
	AppMagn         4.55
	Class           "F5IV-V"
	AbsMagn         4.58
	MassSol         1.38
	RadSol          2.00
	LumBol          6.608104319049843 // 计算的值
	Teff            6544
	FeH             -0.10

	/*BinaryOrbit // 2015ApJ...815...62G
	{
		PeriodDays      6774
		Separation      9.1
		Eccentricity    0.679
		Inclination     31
		Epoch           2450388
		ArgOfPericenter 212.6
		MeanAnomaly     0
	}*/

	BinaryOrbit // 2016ApJ...818...34E
	{
		PeriodDays      6649
		Epoch           2450515
		Eccentricity    0.674
		Separation      9.1
		AscendingNode   0
		ArgOfPericenter 212.9
		Inclination     31
		MeanAnomaly     0
	}
}

Star "PSI1 Dra Ab"
{
	ParentBody      "PSI1 Dra A"
	Class           ""
	AbsMagn         9.08
	MassSol         0.70
	RadSol          0.66
	LumBol          0.1470761705096772 // 计算的值
	Teff            4400
	FeH             0.0
}

// Object * psi01 Dra B  ---  High Proper Motion Star  ---  OID=@327918   (@@7883,6)  ---  coobox=1547 
// Object types: Near-IR Source (λ < 3 µm),Double or Multiple Star,High Proper Motion Star,Star 
Star "PSI1 Dra B"
{
	DateUpdated     "2026-12-05"
	ParentBody      "PSI1 Dra"
	Parallax        44.0496
	AppMagn         5.53
	Class           "F8V"
	MassSol         1.19
	RadSol          1.28
	LumBol          2.1640380656912734 // 计算的值
	Teff            6188
	FeH             -0.03
	Age             3.3
}

// Object * psi01 Dra Bb  ---  Extra-solar Planet  ---  OID=@9918887   (@@-1,255)  ---  coobox=1547 
// Object types: Extra-solar Planet,Star,Extra-solar Planet Candidate 
Planet "PSI1 Dra Bb"
{
	ParentBody      "PSI1 Dra B"
	DiscMethod      "RadVel"
	DiscDate        "2006"
	MassJup         1.53

	Orbit
	{
		SemiMajorAxis   4.43
		PeriodDays      3117
		Eccentricity    0.40
	}
}