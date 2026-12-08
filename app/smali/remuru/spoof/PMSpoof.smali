.class public final Lremuru/spoof/PMSpoof;
.super Ljava/lang/Object;
.implements Ljava/lang/reflect/InvocationHandler;

# Integrity-check spoof for DexProtector (DRE): every IPackageManager call is
# delegated to the real binder proxy; PackageInfo / ApplicationInfo results are
# rewritten so certificate + APK-path checks see the VENDOR certificate and the
# pristine original APK. Every call is logged as "pm-call:<name>" so the device
# log shows exactly which queries DexProtector makes.

.field private final real:Ljava/lang/Object;

.field private final origPath:Ljava/lang/String;

.field private final pkg:Ljava/lang/String;


.method public constructor <init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lremuru/spoof/PMSpoof;->real:Ljava/lang/Object;

    iput-object p2, p0, Lremuru/spoof/PMSpoof;->origPath:Ljava/lang/String;

    iput-object p3, p0, Lremuru/spoof/PMSpoof;->pkg:Ljava/lang/String;

    return-void
.end method


# The vendor signing certificate (423-byte DER, SHA-256 =5f718936...ce63).
.method private static vendorCert()[B
    .locals 1

    const/16 v0, 0x1a7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    return-object v0

    :array_0
    .array-data 1
        48t
        -126t
        1t
        -93t
        48t
        -126t
        1t
        12t
        -96t
        3t
        2t
        1t
        2t
        2t
        4t
        78t
        -87t
        47t
        -87t
        48t
        13t
        6t
        9t
        42t
        -122t
        72t
        -122t
        -9t
        13t
        1t
        1t
        5t
        5t
        0t
        48t
        22t
        49t
        20t
        48t
        18t
        6t
        3t
        85t
        4t
        11t
        19t
        11t
        83t
        97t
        110t
        100t
        32t
        83t
        116t
        117t
        100t
        105t
        111t
        48t
        30t
        23t
        13t
        49t
        49t
        49t
        48t
        50t
        55t
        49t
        48t
        49t
        55t
        49t
        51t
        90t
        23t
        13t
        51t
        54t
        49t
        48t
        50t
        48t
        49t
        48t
        49t
        55t
        49t
        51t
        90t
        48t
        22t
        49t
        20t
        48t
        18t
        6t
        3t
        85t
        4t
        11t
        19t
        11t
        83t
        97t
        110t
        100t
        32t
        83t
        116t
        117t
        100t
        105t
        111t
        48t
        -127t
        -97t
        48t
        13t
        6t
        9t
        42t
        -122t
        72t
        -122t
        -9t
        13t
        1t
        1t
        1t
        5t
        0t
        3t
        -127t
        -115t
        0t
        48t
        -127t
        -119t
        2t
        -127t
        -127t
        0t
        -40t
        -47t
        -3t
        -32t
        -58t
        111t
        40t
        16t
        88t
        4t
        64t
        -61t
        17t
        -10t
        41t
        -30t
        41t
        -113t
        45t
        32t
        41t
        -104t
        60t
        51t
        117t
        -106t
        -47t
        102t
        35t
        49t
        -39t
        38t
        -63t
        63t
        -49t
        -39t
        55t
        -14t
        100t
        -86t
        35t
        55t
        -74t
        79t
        38t
        -98t
        118t
        -114t
        -76t
        -105t
        -23t
        18t
        -25t
        92t
        2t
        -38t
        67t
        101t
        123t
        -114t
        51t
        -109t
        34t
        -82t
        -44t
        -117t
        73t
        38t
        29t
        10t
        122t
        104t
        -92t
        -105t
        -124t
        -93t
        -117t
        -106t
        -92t
        -96t
        -112t
        -57t
        11t
        -52t
        -54t
        -12t
        -63t
        99t
        -7t
        -25t
        51t
        -88t
        95t
        125t
        57t
        49t
        10t
        -79t
        84t
        -37t
        -110t
        79t
        -69t
        90t
        69t
        94t
        -61t
        -101t
        -16t
        -26t
        49t
        115t
        93t
        -43t
        25t
        -51t
        47t
        70t
        -28t
        -4t
        -30t
        -51t
        75t
        49t
        30t
        -65t
        -25t
        -97t
        2t
        3t
        1t
        0t
        1t
        48t
        13t
        6t
        9t
        42t
        -122t
        72t
        -122t
        -9t
        13t
        1t
        1t
        5t
        5t
        0t
        3t
        -127t
        -127t
        0t
        92t
        -99t
        -44t
        69t
        46t
        39t
        32t
        92t
        40t
        -109t
        -74t
        -120t
        -94t
        -89t
        -83t
        -20t
        7t
        22t
        116t
        -67t
        62t
        106t
        -112t
        -90t
        -117t
        -4t
        27t
        -67t
        -25t
        -64t
        112t
        49t
        -93t
        109t
        74t
        -99t
        53t
        -8t
        -62t
        -21t
        84t
        66t
        -97t
        -44t
        -108t
        -120t
        -40t
        78t
        -95t
        52t
        -44t
        -19t
        -27t
        103t
        -48t
        50t
        -69t
        71t
        94t
        -115t
        66t
        -52t
        -35t
        -59t
        34t
        -101t
        -13t
        73t
        -53t
        -34t
        21t
        -21t
        -1t
        -76t
        18t
        -14t
        -81t
        4t
        -127t
        -112t
        105t
        120t
        12t
        -109t
        -12t
        -19t
        -28t
        -14t
        58t
        95t
        53t
        -1t
        89t
        -55t
        -42t
        -42t
        55t
        65t
        106t
        35t
        66t
        93t
        -118t
        122t
        -14t
        -19t
        77t
        -38t
        16t
        -108t
        117t
        94t
        125t
        -40t
        63t
        -58t
        72t
        -78t
        98t
        45t
        -95t
        -77t
        -11t
        -5t
        3t
        44t
        -14t
        39t
    .end array-data
.end method


.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    :try_start_call
    # --- observe the call ---
    const-string v0, "RemuruDiag"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "pm-call:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    # --- delegate to the real binder proxy ---
    iget-object v0, p0, Lremuru/spoof/PMSpoof;->real:Ljava/lang/Object;

    invoke-virtual {p2, v0, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1
    :try_end_call
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_call .. :try_end_call} :ite
    .catch Ljava/lang/Throwable; {:try_start_call .. :try_end_call} :throw_other

    :try_patch
    # ---------- installer spoof (DRE queries this during loadLibrary) ----------
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "InstallerPackageName"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :try_isrc_name

    goto :inst_matched

    :try_isrc_name
    const-string v3, "InstallSourceInfo"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :try_ai

    :inst_matched
    # scope: only rewrite results for OUR package (args[0])
    if-eqz p3, :ret

    array-length v4, p3

    if-eqz v4, :ret

    const/4 v4, 0x0

    aget-object v4, p3, v4

    instance-of v5, v4, Ljava/lang/String;

    if-eqz v5, :ret

    iget-object v5, p0, Lremuru/spoof/PMSpoof;->pkg:Ljava/lang/String;

    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :ret

    # which one is it?
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "InstallerPackageName"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :build_isrc

    const-string v1, "com.sand.airdroidkidsw"

    const-string v2, "RemuruDiag"

    const-string v3, "pm-patch:installer"

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :try_end_patch

    :build_isrc
    new-instance v5, Landroid/content/pm/InstallSourceInfo;

    const-string v2, "com.sand.airdroidkidsw"

    const/4 v6, 0x0

    invoke-direct {v5, v2, v2, v6}, Landroid/content/pm/InstallSourceInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object v1, v5

    const-string v2, "RemuruDiag"

    const-string v3, "pm-patch:installSource"

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :try_end_patch

    # ---------- ApplicationInfo results (getApplicationInfo etc.) ----------
    :try_ai
    instance-of v2, v1, Landroid/content/pm/ApplicationInfo;

    if-eqz v2, :try_pi

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "ApplicationInfo"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :try_pi

    check-cast v1, Landroid/content/pm/ApplicationInfo;

    iget-object v2, v1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    iget-object v3, p0, Lremuru/spoof/PMSpoof;->pkg:Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :ret

    iget-object v2, p0, Lremuru/spoof/PMSpoof;->origPath:Ljava/lang/String;

    iput-object v2, v1, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    iput-object v2, v1, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    goto :try_end_patch

    # ---------- PackageInfo results (getPackageInfo etc.) ----------
    :try_pi
    instance-of v2, v1, Landroid/content/pm/PackageInfo;

    if-eqz v2, :ret

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "PackageInfo"

    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :ret

    check-cast v1, Landroid/content/pm/PackageInfo;

    iget-object v2, v1, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    iget-object v3, p0, Lremuru/spoof/PMSpoof;->pkg:Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :ret

    # signatures[0] = vendor certificate (old GET_SIGNATURES API)
    const/4 v2, 0x1

    new-array v2, v2, [Landroid/content/pm/Signature;

    invoke-static {}, Lremuru/spoof/PMSpoof;->vendorCert()[B

    move-result-object v4

    new-instance v5, Landroid/content/pm/Signature;

    invoke-direct {v5, v4}, Landroid/content/pm/Signature;-><init>([B)V

    const/4 v3, 0x0

    aput-object v5, v2, v3

    iput-object v2, v1, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    # APK path seen through PackageInfo.applicationInfo
    iget-object v3, v1, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    if-eqz v3, :no_ai

    iget-object v4, p0, Lremuru/spoof/PMSpoof;->origPath:Ljava/lang/String;

    iput-object v4, v3, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    iput-object v4, v3, Landroid/content/pm/ApplicationInfo;->publicSourceDir:Ljava/lang/String;

    :no_ai
    # signingInfo (new GET_SIGNING_CERTIFICATES API), best effort
    invoke-static {v2}, Lremuru/spoof/PMSpoof;->makeSigningInfo([Landroid/content/pm/Signature;)Landroid/content/pm/SigningInfo;

    move-result-object v4

    if-eqz v4, :no_si

    const-string v5, "android.content.pm.PackageInfo"

    invoke-static {v5}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v5

    const-string v6, "signingInfo"

    invoke-virtual {v5, v6}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v5

    const/4 v6, 0x1

    invoke-virtual {v5, v6}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    invoke-virtual {v5, v1, v4}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :no_si
    :try_end_patch
    .catch Ljava/lang/Throwable; {:try_patch .. :try_end_patch} :ret

    :ret
    return-object v1

    :ite
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :ite_self

    throw v1

    :ite_self
    throw v0

    :throw_other
    move-exception v0

    throw v0
.end method


# Build an android.content.pm.SigningInfo wrapping the vendor signatures.
# Reflection-only: returns null on any failure (caller skips the spoof).
.method private static makeSigningInfo([Landroid/content/pm/Signature;)Landroid/content/pm/SigningInfo;
    .locals 7

    :try_start
    const-string v0, "android.content.pm.SigningDetails"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaredConstructors()[Ljava/lang/reflect/Constructor;

    move-result-object v1

    const/4 v3, 0x0

    :find_loop
    array-length v2, v1

    if-ge v3, v2, :fail

    aget-object v4, v1, v3

    invoke-virtual {v4}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v5

    array-length v2, v5

    if-eqz v2, :find_next

    const/4 v2, 0x0

    aget-object v2, v5, v2

    const-class v0, [Landroid/content/pm/Signature;

    if-ne v2, v0, :find_next

    goto :build_args

    :find_next
    add-int/lit8 v3, v3, 0x1

    goto :find_loop

    :build_args
    # v4 = selected SigningDetails constructor, v5 = param types, p0 = signatures
    array-length v2, v5

    new-array v6, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    :arg_loop
    if-ge v3, v2, :args_done

    aget-object v0, v5, v3

    if-nez v3, :chk_prim

    const-class v1, [Landroid/content/pm/Signature;

    if-ne v0, v1, :chk_prim

    aput-object p0, v6, v3

    goto :arg_next

    :chk_prim
    const-class v1, I

    if-ne v0, v1, :chk_z

    const/4 v1, 0x2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    aput-object v1, v6, v3

    goto :arg_next

    :chk_z
    const-class v1, Z

    if-ne v0, v1, :arg_null

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    aput-object v1, v6, v3

    goto :arg_next

    :arg_null
    const/4 v1, 0x0

    aput-object v1, v6, v3

    :arg_next
    add-int/lit8 v3, v3, 0x1

    goto :arg_loop

    :args_done
    invoke-virtual {v4, v6}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    # SigningInfo: first constructor with exactly one parameter
    const-string v1, "android.content.pm.SigningInfo"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getDeclaredConstructors()[Ljava/lang/reflect/Constructor;

    move-result-object v2

    const/4 v5, 0x0

    :si_loop
    array-length v3, v2

    if-ge v5, v3, :fail

    aget-object v6, v2, v5

    invoke-virtual {v6}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v4

    array-length v4, v4

    const/4 v3, 0x1

    if-ne v4, v3, :si_next

    goto :si_invoke

    :si_next
    add-int/lit8 v5, v5, 0x1

    goto :si_loop

    :si_invoke
    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object v0, v4, v3

    invoke-virtual {v6, v4}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/pm/SigningInfo;

    return-object v0

    :fail
    const/4 v0, 0x0

    return-object v0
    :try_end
    .catch Ljava/lang/Throwable; {:try_start .. :try_end} :catch_all

    :catch_all
    const/4 v0, 0x0

    return-object v0
.end method
