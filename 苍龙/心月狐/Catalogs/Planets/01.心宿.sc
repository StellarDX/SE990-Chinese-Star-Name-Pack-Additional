// Object * 12 Sco A  ---  Double or Multiple Star  ---  OID=@2378054   (@@50380,19)  ---  coobox=16609 
// Object types: Double or Multiple Star,Double or Multiple Star,Star 
// NoirLab: https://www.ctio.noirlab.edu/~atokovin/stars/stars.php?cat=HIP&number=79399
Barycenter "12 Sco A/Gaia DR3 6042159790157494912/ADS 9953 A/CD-28 11962A/CSI-28 11962 22/WDS J16123-2825Aa,Ab/TYC 6805-1907-1/** HJ 4839A/** HUB 16/WDS J16123-2825A/HD 145483A/c1 Sco A/Gaia DR2 6042159790157494912"
{
	ParentBody      "12 Sco"
	BinaryOrbit     
	{
		Period          3150
		Separation      334.883840124294 // 3.60 asec
	}
}

Star "12 Sco Aa"
{
	DateUpdated     "2024-05-29"
	ParentBody      "12 Sco A"
	Parallax        9.9483
	AppMagn         5.8
	Class           "B9V"
	AbsMagn         0.56
	MassSol         2.939
	Radius          1700723.79122083 // 计算的值
	LumBol          91
	Teff            11402
	Age             0.150

	BinaryOrbit     
	{
		Period          46.324
		Separation      20.3059038675047 // 0.202 asec
	}
}

Star "12 Sco Ab"
{
	DateUpdated     "2024-05-29"
	ParentBody      "12 Sco A"
	Class           "K7.9IVXR?"
	MassSol         1.46
}

// Object * 12 Sco B  ---  Star  ---  OID=@2378387   (@@111807,5)  ---  coobox=16609 
// Object types: Double or Multiple Star,Star 
Star "12 Sco B/Gaia DR3 6042159790157494784/HD 145483B/WDS J16123-2825B/ADS 9953 B/CD-28 11962B/CSI-28 11962 23/** HJ 4839B/TYC 6805-1907-2/Gaia DR2 6042159790157494784/c1 Sco B"
{
	DateUpdated     "2024-05-29"
	ParentBody      "12 Sco"
	Parallax        10.5471
	Class           "F3V"
	MassSol         1.42
}

// Object * c02 Sco  ---  Spectroscopic Binary  ---  OID=@2400785   (@@50694,3)  ---  coobox=16612 
// Object types: Spectroscopic Binary,Rotating Variable,Mid-IR Source (3 to 30 µm),Near-IR Source (λ < 3 µm),Spectroscopic Binary,Star,Infra-Red Source,UV-emission Source,X-ray Source 
Star "13 Sco A"
{
	DateUpdated     "2024-05-29"
	ParentBody      "13 Sco"
	Class           "B2V"
	AbsMagn         -1.27 // 计算的值
	MassSol         7.80
	Radius          2211343.21046619 // 计算的值
	LumBol          3020
	Teff            24000
	Age             0.11

	BinaryOrbit     
	{
		PeriodDays      5.7805
		Eccentricity    0.19
		Epoch           2443298.40
		ArgOfPericenter 295
		MeanAnomaly     0
	}
}

Star "13 Sco B"
{
	DateUpdated     "2024-05-29"
	ParentBody      "13 Sco"
	Class           ""
	MassSol         1.12
}

// Object * rho Oph  ---  Double or Multiple Star  ---  OID=@2482782   (@@51029,0)  ---  coobox=16635 
// Object types: Near-IR Source (λ < 3 µm),Double or Multiple Star,Star,UV-emission Source,X-ray Source 
// NoirLab: 
// C: https://www.ctio.noirlab.edu/~atokovin/stars/stars.php?cat=HD&number=147932

Remove "RHO Oph A" {ParentBody "RHO Oph"}
Remove "RHO Oph B" {ParentBody "RHO Oph"}

Barycenter "RHO Oph/TIC 203822408/HIP 80473/5 Oph/ADS 10049 AB/CCDM J16255-2327AB/CD-23 12861/CSI-23 12861 23/HIC 80473/IDS 16196-2313 AB/UBV 13904/VDB 106/[B10] 4178/WDS J16256-2327AB/** H 19AB/** H 219AB/2MASS J16253509-2326486/[SC96] Oph 63/1RXS J162535.1-232611/RX J1625.5-2326"
{
	DateUpdated     "2027-01-02"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              16 25 35.11766
	Dec             -23 26 49.815
	Parallax        9.03
	AppMagn         4.63
	ParentBody      "ADS 10049"
	Class           "B2IV+B2V"
}

// Object HD 147932  ---  Double or Multiple Star  ---  OID=@2509785   (@@51023,2)  ---  coobox=16638 
// Object types: Rotating Variable,Near-IR Source (λ < 3 µm),Double or Multiple Star,Mid-IR Source (3 to 30 µm),Star,Star 
Barycenter "HD 147932/TIC 203822414/HIP 80474/Gaia DR3 6050945747052676352/ADS 10049 C/CCDM J16255-2327C/CD-23 12862/CPD-23 6370/GC 22080/GCRV 9446/GEN# +1.00147932/GSC 06794-00548/HIC 80474/PPM 265515/ROT 2332/SAO 184383/SKY# 29621/SRS 13567/TYC 6794-548-1/UBV M 21411/YZ 113 11475/uvby98 100147932/2MASS J16253507-2324186/EPIC 204165788/SSTc2d J162535.1-232419/WDS J16256-2327C/WEB 13616/Gaia DR2 6050945747052676352/Gaia DR1 6050945742755793408"
{
	DateUpdated     "2027-01-02"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              16 25 35.0813422344
	Dec             -23 24 18.806143896
	Parallax        8.1169
	AppMagn         7.27
	ParentBody      "ADS 10049"
	Class           "B7V"

	Orbit     
	{
		SemiMajorAxis   17000
		ArgOfPericenter 0
		MeanAnomaly     0
	}
}

// Object HD 147888  ---  Double or Multiple Star  ---  OID=@2482780   (@@51028,0)  ---  coobox=16635 
// Object types: Rotating Variable,Near-IR Source (λ < 3 µm),Double or Multiple Star,Mid-IR Source (3 to 30 µm),Star 
Barycenter "HD 147888/TIC 203822321/** BU 1115/HIP 80461/Gaia DR3 6050944063425483520/ADS 10049 DE/CCDM J16255-2327DE/CD-23 12860/CPD-23 6368/GC 22070/GCRV 9442/GSC 06794-00550/HGAM 2056/HIC 80461/PPM 265512/ROT 2329/SAO 184377/SKY# 29612/TYC 6794-550-1/UBV 13900/YZ 113 11472/2MASS J16252427-2327367/SSTc2d J162524.3-232737/WDS J16256-2327DE/EPIC 204151925/WEB 13609/Gaia DR2 6050944063425483520/GEN# +1.00147888"
{
	DateUpdated     "2027-01-02"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              16 25 24.2915998776
	Dec             -23 27 36.747568152
	Parallax        8.0932
	AppMagn         6.74
	ParentBody      "ADS 10049"
	Class           "B3V"

	Orbit     
	{
		SemiMajorAxis   19000
		ArgOfPericenter 252.5
		MeanAnomaly     0
	}
}

// ----------------------------------------------------------------------------------------------------

// Object * rho Oph A  ---  Spectroscopic Binary  ---  OID=@11633968   (@@-1,255)  ---  coobox=16635 
// Object types: Spectroscopic Binary,Double or Multiple Star,Star,Star,Star 
Barycenter "RHO Oph A/Gaia DR3 6050943410590451456/TYC 6794-549-1/uvby98 100147933/5 Oph A/ADS 10049 A/CCDM J16255-2327A/CD-23 12861A/CPD-23 6369A/CSI-23 12861 21/GC 22079/GCRV 9445/HD 147933/HR 6112/IDS 16196-2313 A/JP11 2740/PMC 90-93 6518/PPM 265516/ROT 2333/SAO 184382/SKY# 29620/UBV M 21412/ALS 15028/WDS J16256-2327A/WEB 13617/Gaia DR2 6050943406293584768/[MMG98] RX J1625.5-2326a"
{
	DateUpdated     "2027-01-02"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              16 25 35.118571128
	Dec             -23 26 49.831640736
	Parallax        7.261
	AppMagn         5.05
	ParentBody      "HIP 80473"
	Class           "B1V"

	BinaryOrbit
	{
		Period          2398
		Separation      344 // 4.25 asec
		Eccentricity    0.675
		Inclination     135.3
		AscendingNode   77.5
		Epoch           2570978.732399487
		ArgOfPericenter 46.1
		MeanAnomaly     0
	}
}

// Object * rho Oph B  ---  Star  ---  OID=@11608303   (@@-1,255)  ---  coobox=16635 
// Object types: Double or Multiple Star,Star,Infra-Red Source 
Star "RHO Oph B/Gaia DR3 6050943410590451328/TYC 6794-549-2/5 Oph B/ADS 10049 B/CCDM J16255-2327B/CD-23 12861B/CPD-23 6369B/CSI-23 12861 22/Elia 2-67/GC 22078/GCRV 9444/HD 147934/HR 6113/IRAS 16225-2319/ROT 2334/SAO 184381/UBV 13903/ALS 15029/WDS J16256-2327B/WEB 13618/Gaia DR2 6050943410590451328/[MMG98] RX J1625.5-2326b"
{
	DateUpdated     "2027-01-02"
	// Coordinate System: ICRS, Epoch: J2000, Equinox: 2000 
	RA              16 25 35.0324153856
	Dec             -23 26 46.923516744
	Parallax        5.4764
	AppMagn         6.66
	ParentBody      "HIP 80473"
	Class           "B2V"
	AbsMagn         -1.4250241910682748 // +1.7775 (DR4)
	MassSol         4.507
	RadSol          6.78
	LumBol          8046
	Teff            11568
	FeH             0.35
}

// ----------------------------------------------------------------------------------------------------

Barycenter "HD 147932 Cab"
{
	ParentBody      "HD 147932"
	BinaryOrbit // Gaia DR4 OrbitalAlternativeMultiple
	{
		PeriodDays      4009.154313077034
		Separation      9.088873391628924 // 5.290580905170789 mas (A)
		Eccentricity    0.3674117435224261
		Inclination     23.154975591126433
		AscendingNode   28.375027933508992
		Epoch           2458068.353001803079 // 2017.5 + 132.081125035779 d
		ArgOfPericenter 303.4203349324934
		MeanAnomaly     0
	}
}

Star "HD 147932 Cc"
{
	DateUpdated     "2027-01-02"
	ParentBody      "HD 147932"
	Class           "M IV"
	MassSol         0.40 // 根据主星轨道计算的结果为0.4017101461449812
	RadSol          0.89
	LumBol          0.11205643402395721 // 计算的值
	Teff            3540
	Age             0 // 前主序红矮星
}

// ----------------------------------------------------------------------------------------------------

Star "HD 147888 D"
{
	DateUpdated     "2027-01-02"
	ParentBody      "HD 147888"
	Class           "B3V"
	AbsMagn         -0.4293986357221895 // +1.71
	MassSol         3.06 // 4.9
	RadSol          2.425
	LumBol          811.4015373966641 // 计算的值
	Teff            19783 // Gaia DR4
	FeH             -0.795
	Age             0.04466835921509635 // log(Age) = 7.65

	BinaryOrbit
	{
		Period          675.5
		Separation      111.84939091904663 // 1.01 asec
		Eccentricity    0.707
		Inclination     134.8
		AscendingNode   152.7
		Epoch           2454685.6163076162
		ArgOfPericenter 80.4
		MeanAnomaly     0
	}
}

Star "HD 147888 E"
{
	DateUpdated     "2027-01-02"
	ParentBody      "HD 147888"
	Class           ""
	MassSol         1.97
}

// ----------------------------------------------------------------------------------------------------

Star "RHO Oph Aa"
{
	DateUpdated     "2027-01-02"
	ParentBody      "RHO Oph A"
	Class           "B2/3V"
	AbsMagn         -2.5
	MassSol         9.21
	RadSol          4.2
	LumBol          4270
	Teff            23000
	RotationPeriod  28.92
	Age             0.015

	BinaryOrbit
	{
		PeriodDays      87.831
		Separation      0.995
		Eccentricity    0.17931
		Inclination     71.348
		AscendingNode   303.385
		Epoch           2460101.11
		ArgOfPericenter 184.80
		MeanAnomaly     0
	}
}

Star "RHO Oph Ab"
{
	DateUpdated     "2027-01-02"
	ParentBody      "RHO Oph A"
	Class           ""
	MassSol         7.79
	RadSol          3.1
	LumBol          1000
	Teff            19000
	Age             0.015
}

// ----------------------------------------------------------------------------------------------------

Star "HD 147932 Ca"
{
	DateUpdated     "2027-01-02"
	ParentBody      "HD 147932 Cab"
	Class           "B7V"
	AbsMagn         0.2 // MBol = -1.3 + (-1.5) (BC)
	MassSol         4.8
	RadSol          2.6
	LumBol          400
	Teff            16800
	RotationPeriod  20.73351768
	Age             0.007

	BinaryOrbit // Gaia DR4 OrbitalAlternativeMultiple
	{
		PeriodDays      99.78051136479341
		Separation      0.7581311417873882 // 1.2179883896116124 mas (A)
		Eccentricity    0.36313696944762264
		Inclination     25.839677829023582
		AscendingNode   146.90536797508196
		Epoch           2457918.86685142589795 // 2017.5 - 17.40502534140205 d
		ArgOfPericenter 111.88578395385333
		MeanAnomaly     0
	}
}

Star "HD 147932 Cb"
{
	DateUpdated     "2027-01-02"
	ParentBody      "HD 147932 Cab"
	Class           "F-G"
	MassSol         1.03 // 根据主星轨道计算的结果为1.038807914014017
	RadSol          1.31
	LumBol          0.5689613556226287 // 计算的值
	Teff            4380
}

// ----------------------------------------------------------------------------------------------------


// Object * 15 Oph  ---  Spectroscopic Binary  ---  OID=@2510266   (@@52045,5)  ---  coobox=16988 
// Object types: Spectroscopic Binary,Near-IR Source (λ < 3 µm),Star,UV-emission Source 
Star "15 Oph A"
{
	DateUpdated     "2024-05-29"
	ParentBody      "15 Oph"
	Class           "F3V"
	AbsMagn         1.58 // 计算的值
	//MassSol         // log(g) = 3.471 cm/s^2
	Teff            6533
	FeH             0.127

	BinaryOrbit     
	{
		RefPlane        "Equator"
		SemiMajorAxis   5.13576953
		Eccentricity    0.493603307
		Inclination     -1.2223773
		AscendingNode   0
		ArgOfPericenter 62.8601723
		MeanAnomaly     -73.3428829
	}
}

Star "15 Oph B"
{
	ParentBody      "15 Oph"
	Class           "G4.5?"
}