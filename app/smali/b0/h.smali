.class public final Lb0/h;
.super Ljava/lang/Object;
.source "HCTSolver.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0007\n\u0002\u0010\u0013\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0010\u0011\n\u0002\u0008\u0016\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u0007J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\'\u0010\u0010\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0014J\'\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\'\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\u0015\u001a\u00020\u000c2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ/\u0010 \u001a\u00020\u000c2\u0006\u0010\u0015\u001a\u00020\u000c2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u001f\u0010\'\u001a\u00020\u000c2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008\'\u0010(J%\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u000c0*2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010+J\u0017\u0010,\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u0017\u0010.\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008.\u0010-J\u001f\u0010\u0011\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010/J\u0017\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u00081\u0010\u0007J\'\u00104\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u00084\u00105J\u0017\u0010&\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008&\u0010\u0007J%\u00109\u001a\u00020\u001e2\u0006\u00107\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0004\u00a2\u0006\u0004\u00089\u00105R\u001a\u0010;\u001a\u0008\u0012\u0004\u0012\u00020\u000c0*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010:R\u001a\u0010<\u001a\u0008\u0012\u0004\u0012\u00020\u000c0*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010:R\u0014\u0010>\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010=R\u0014\u0010?\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010=\u00a8\u0006@"
    }
    d2 = {
        "Lb0/h;",
        "",
        "<init>",
        "()V",
        "",
        "angle",
        "o",
        "(D)D",
        "rgbComponent",
        "r",
        "component",
        "d",
        "",
        "linrgb",
        "h",
        "([D)D",
        "a",
        "b",
        "c",
        "",
        "(DDD)Z",
        "source",
        "mid",
        "target",
        "i",
        "(DDD)D",
        "t",
        "l",
        "([DD[D)[D",
        "coordinate",
        "",
        "axis",
        "p",
        "([DD[DI)[D",
        "x",
        "k",
        "(D)Z",
        "y",
        "n",
        "m",
        "(DI)[D",
        "targetHue",
        "",
        "(DD)[[D",
        "f",
        "(D)I",
        "e",
        "(DD)I",
        "adapted",
        "j",
        "hueRadians",
        "chroma",
        "g",
        "(DDD)I",
        "degrees",
        "hueDegrees",
        "lstar",
        "q",
        "[[D",
        "SCALED_DISCOUNT_FROM_LINRGB",
        "LINRGB_FROM_SCALED_DISCOUNT",
        "[D",
        "Y_FROM_LINRGB",
        "CRITICAL_PLANES",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Lb0/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:[[D
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:[[D
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:[D
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:[D
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    new-instance v1, Lb0/h;

    .line 4
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 7
    sput-object v1, Lb0/h;->a:Lb0/h;

    .line 9
    new-array v1, v0, [D

    .line 11
    fill-array-data v1, :array_0

    .line 14
    new-array v2, v0, [D

    .line 16
    fill-array-data v2, :array_1

    .line 19
    new-array v3, v0, [D

    .line 21
    fill-array-data v3, :array_2

    .line 24
    filled-new-array {v1, v2, v3}, [[D

    .line 27
    move-result-object v1

    .line 28
    sput-object v1, Lb0/h;->b:[[D

    .line 30
    new-array v1, v0, [D

    .line 32
    fill-array-data v1, :array_3

    .line 35
    new-array v2, v0, [D

    .line 37
    fill-array-data v2, :array_4

    .line 40
    new-array v3, v0, [D

    .line 42
    fill-array-data v3, :array_5

    .line 45
    filled-new-array {v1, v2, v3}, [[D

    .line 48
    move-result-object v1

    .line 49
    sput-object v1, Lb0/h;->c:[[D

    .line 51
    new-array v0, v0, [D

    .line 53
    fill-array-data v0, :array_6

    .line 56
    sput-object v0, Lb0/h;->d:[D

    .line 58
    const/16 v0, 0xff

    .line 60
    new-array v0, v0, [D

    .line 62
    fill-array-data v0, :array_7

    .line 65
    sput-object v0, Lb0/h;->e:[D

    .line 67
    const/16 v0, 0x8

    .line 69
    sput v0, Lb0/h;->f:I

    .line 71
    return-void

    .line 11
    nop

    :array_0
    .array-data 8
        0x3f53aca939f9bf80L    # 0.001200833568784504
        0x3f63938d761f2c49L    # 0.002389694492170889
        0x3f32527a6d20ac99L    # 2.795742885861124E-4
    .end array-data

    .line 16
    :array_1
    .array-data 8
        0x3f434dcd39abd367L    # 5.891086651375999E-4
        0x3f686678fe3bac59L    # 0.0029785502573438758
        0x3f356f44653168daL    # 3.270666104008398E-4
    .end array-data

    .line 21
    :array_2
    .array-data 8
        0x3f1a99547f1efd1dL    # 1.0146692491640572E-4
        0x3f4193d4431726edL    # 5.364214359186694E-4
        0x3f6b0448268cc828L    # 0.0032979401770712076
    .end array-data

    .line 32
    :array_3
    .array-data 8
        0x409574e125da5040L    # 1373.2198709594231
        -0x3f6ece4cad95c798L    # -1100.4251190754821
        -0x3fe2e2a16cb12fbfL    # -7.278681089101213
    .end array-data

    .line 37
    :array_4
    .array-data 8
        -0x3f8f02f1ca687dc0L    # -271.815969077903
        0x40817d43adeec650L    # 559.6580465940733
        -0x3fbfc50f292cbe56L    # -32.46047482791194
    .end array-data

    .line 42
    :array_5
    .array-data 8
        0x3fff658a28353577L    # 1.9622899599665666
        -0x3fb369c071f80c3fL    # -57.173814538844006
        0x40734b92b7c34f82L    # 308.7233197812385
    .end array-data

    .line 53
    :array_6
    .array-data 8
        0x3fcb367a0f9096bcL    # 0.2126
        0x3fe6e2eb1c432ca5L    # 0.7152
        0x3fb27bb2fec56d5dL    # 0.0722
    .end array-data

    .line 62
    :array_7
    .array-data 8
        0x3f8f14c71b1e49e2L    # 0.015176349177441876
        0x3fa74f955456b769L    # 0.045529047532325624
        0x3fb36cfc70f2ee2dL    # 0.07588174588720938
        0x3fbb322e37ba80a6L    # 0.10623444424209313
        0x3fc17bafff41098eL    # 0.13658714259697685
        0x3fc55e48e2a4d2cbL    # 0.16693984095186062
        0x3fc940e1c6089c06L    # 0.19729253930674434
        0x3fcd237aa96c6543L    # 0.2276452376616281
        0x3fd08309c6681740L    # 0.2579979360165119
        0x3fd274563819fbdeL    # 0.28835063437139563
        0x3fd467b652dbc0b0L    # 0.3188300904430532
        0x3fd675920d7da7b7L    # 0.350925934958123
        0x3fd8a114458f16a8L    # 0.3848314933096426
        0x3fdaeab2941ce8eeL    # 0.42057480301049466
        0x3fdd52dff06864acL    # 0.458183274052838
        0x3fdfda0cd6afa026L    # 0.4976837250274023
        0x3fe14053b5ba9b10L    # 0.5391024159806381
        0x3fe2a38dcdd9d833L    # 0.5824650784040898
        0x3fe416e99d2c6dbcL    # 0.6277969426914107
        0x3fe59a9b0dabee07L    # 0.6751227633498623
        0x3fe72ed5164ae78aL    # 0.7244668422128921
        0x3fe8d3c9c675c021L    # 0.775853049866786
        0x3fea89aa50b7831bL    # 0.829304845476233
        0x3fec50a71498c460L    # 0.8848452951698498
        0x3fee28efa7cbf7abL    # 0.942497089126609
        0x3ff009596f5c1eb0L    # 1.0022825574869039
        0x3ff1070f6a38d1ecL    # 1.0642236851973577
        0x3ff20db079160f60L    # 1.1283421258858297
        0x3ff31d52fb1a7c13L    # 1.1946592148522128
        0x3ff4360cfd3e997fL    # 1.2631959812511864
        0x3ff557f43d5f1b72L    # 1.3339731595349034
        0x3ff6831e2d2090c9L    # 1.407011200216447
        0x3ff7b79ff4a81f49L    # 1.4823302800086415
        0x3ff8f58e752cb288L    # 1.5599503113873272
        0x3ffa3cfe4b63a8afL    # 1.6398909516233677
        0x3ffb8e03d1cbbd1eL    # 1.7221716113234105
        0x3ffce8b322d8ae77L    # 1.8068114625156377
        0x3ffe4d201b01e2ceL    # 1.8938294463134073
        0x3fffbb5e5ab6180fL    # 1.9832442801866852
        0x400099c0a41b0043L    # 2.075074464868551
        0x40015ace08abc052L    # 2.1693382909216234
        0x400220e0d6998f93L    # 2.2660538449872063
        0x4002ec026ede8ab3L    # 2.36523901573795
        0x4003bc3c18a5a895L    # 2.4669114995532007
        0x400491970204ce3aL    # 2.5710888059345764
        0x40056c1c40ae8440L    # 2.6777882626779785
        0x40064bd4d29bd0e9L    # 2.7870270208169257
        0x400730c99eaeafeeL    # 2.898822059350997
        0x40081b03754d97e3L    # 3.0131901897720907
        0x40090a8b10f874ddL    # 3.1301480604002863
        0x4009ff6916d77856L    # 3.2497121605402226
        0x400af9a61744174aL    # 3.3718988244681087
        0x400bf94a8e4c897dL    # 3.4967242352587946
        0x400cfe5ee43216c1L    # 3.624204428461639
        0x400e08eb6de279d2L    # 3.754355295633311
        0x400f18f86d6c9be2L    # 3.887192587735158
        0x401017470938736eL    # 4.022731918402185
        0x4010a4da3d46b461L    # 4.160988767090289
        0x40113539d8e2ff50L    # 4.301978482107941
        0x4011c869d9745cf2L    # 4.445716283538092
        0x40125e6e33f75806L    # 4.592217266055746
        0x4012f74ad52cb09aL    # 4.741496401646282
        0x40139303a1c66fdaL    # 4.893568542229298
        0x4014319c7693702aL    # 5.048448422192488
        0x4014d31928a96beaL    # 5.20615066083972
        0x4015777d858da48eL    # 5.3666897647573375
        0x40161ecd535c325bL    # 5.5300801301023865
        0x4016c90c50ee0c43L    # 5.696336044816294
        0x4017763e35fdd6a4L    # 5.865471690767354
        0x40182666b34b8667L    # 6.037501145825082
        0x4018d98972bee5cfL    # 6.212438385869475
        0x40198faa17890716L    # 6.390297286737924
        0x401a48cc3e44b09eL    # 6.571091626112461
        0x401b04f37d15cd99L    # 6.7548350853498045
        0x401bc42363c7eda2L    # 6.941541251256611
        0x401c865f7bebdd24L    # 7.131223617812143
        0x401d4bab48f46014L    # 7.323895587840543
        0x401e140a485217a5L    # 7.5195704746346665
        0x401edf7ff18e9b89L    # 7.7182615035334345
        0x401fae0fb666ceb6L    # 7.919981813454504
        0x40203fde81723bbfL    # 8.124744458384042
        0x4020aa459ebb90eeL    # 8.332562408825165
        0x4021163ee38629a1L    # 8.543448553206703
        0x402183cbfd938b07L    # 8.757415699253682
        0x4021f2ee97fb71b0L    # 8.974476575321063
        0x402263a85b36f868L    # 9.194643831691977
        0x4022d5faed2b7406L    # 9.417930041841839
        0x402349e7f13506c4L    # 9.644347703669503
        0x4023bf710830edd2L    # 9.873909240696694
        0x40243697d0878b80L    # 10.106627003236781
        0x4024af5de6363078L    # 10.342513269534024
        0x402529c4e2d8a631L    # 10.58158024687427
        0x4025a5ce5db27ccdL    # 10.8238400726681
        0x4026237bebb81e6fL    # 11.069304815507364
        0x4026a2cf1f97aa0eL    # 11.317986476196008
        0x402723c989c19785L    # 11.569896988756009
        0x4027a66cb87126f5L    # 11.825048221409341
        0x40282aba37b49ccdL    # 12.083451977536606
        0x4028b0b391754c8fL    # 12.345119996613247
        0x4029385a4d7f7392L    # 12.610063955123938
        0x4029c1aff189e588L    # 12.878295467455942
        0x402a4cb6013d8c16L    # 13.149826086772048
        0x402ad96dfe3cbaefL    # 13.42466730586372
        0x402b67d9682a59d7L    # 13.702830557985108
        0x402bf7f9bcb0e5dbL    # 13.984327217668513
        0x402c89d077894ae9L    # 14.269168601521828
        0x402d1d5f12819719L    # 14.55736596900856
        0x402db2a7058388a2L    # 14.848930523210871
        0x402e49a9c69af7d4L    # 15.143873411576273
        0x402ee268c9fc1dedL    # 15.44220572664832
        0x402f7ce58209ba02L    # 15.743938506781891
        0x40300c90afad8a5bL    # 16.04908273684337
        0x40305b8ee860f20bL    # 16.35764934889634
        0x4030ab6e21a80812L    # 16.66964922287304
        0x4030fc2f112eac90L    # 16.985093187232053
        0x40314dd26bc67044L    # 17.30399201960269
        0x4031a058e5694aa2L    # 17.62635644741625
        0x4031f3c3313c4220L    # 17.95219714852476
        0x40324812019206eaL    # 18.281524751807332
        0x40329d4607ed8070L    # 18.614349837764564
        0x4032f35ff5044e3bL    # 18.95068293910138
        0x40334a6078c13c38L    # 19.290534541298456
        0x4033a2484246aaf7L    # 19.633915083172692
        0x4033fb17fff0ec0bL    # 19.98083495742689
        0x403454d05f589306L    # 20.331304511189067
        0x4034af720d54bb29L    # 20.685334046541502
        0x40350afdb5fd424fL    # 21.042933821039977
        0x4035677404acf91aL    # 21.404114048223256
        0x4035c4d5a403c8daL    # 21.76888489811322
        0x403623233de8cf6cL    # 22.137256497705877
        0x4036825d7b8c711bL    # 22.50923893145328
        0x4036e285056a611fL    # 22.884842241736916
        0x4037439a834ba09cL    # 23.264076429332462
        0x4037a59e9c487496L    # 23.6469514538663
        0x40380891f6ca5311L    # 24.033477234264016
        0x40386c75388dc754L    # 24.42366364919083
        0x4038d14906a44df5L    # 24.817520537484558
        0x4039370e0576286fL    # 25.21505769858089
        0x40399dc4d8c428bdL    # 25.61628489293138
        0x403a056e23a9751fL    # 26.021211842414342
        0x403a6e0a889d441aL    # 26.429848230738664
        0x403ad79aa9749101L    # 26.842203703840827
        0x403b421f2763c940L    # 27.258287870275353
        0x403bad98a3007244L    # 27.678110301598522
        0x403c1a07bc42c8a7L    # 28.10168053274597
        0x403c876d12875855L    # 28.529008062403893
        0x403cf5c944908e0fL    # 28.96010235337422
        0x403d651cf0884284L    # 29.39497283293396
        0x403dd568b4013ebdL    # 29.83362889318845
        0x403e46ad2bf8bab1L    # 30.276079891419332
        0x403eb8eaf4d7d567L    # 30.722335150426627
        0x403f2c22aa75073fL    # 31.172403958865512
        0x403fa054e8158e76L    # 31.62629557157785
        0x40400ac124376ae6L    # 32.08401920991837
        0x404045d5b2d3eadeL    # 32.54558406207592
        0x404081686cad3812L    # 33.010999283389665
        0x4040bd799e4a633aL    # 33.4802739966603
        0x4040fa0993ed4580L    # 33.953417292456834
        0x4041371899932659L    # 34.430438229418264
        0x404174a6faf55f12L    # 34.911345834551085
        0x4041b2b50389fbc7L    # 35.39614910352207
        0x4041f142fe8459f4L    # 35.88485700094671
        0x4042305136d5c4beL    # 36.37747846067349
        0x40426fdff72e0ed9L    # 36.87402238606382
        0x4042afef89fc2a2bL    # 37.37449765026789
        0x4042f080396ebd4eL    # 37.87891309649659
        0x404331924f74b6c1L    # 38.38727753828926
        0x4043732615bdde1fL    # 38.89959975977785
        0x4043b53bd5bb6319L    # 39.41588851594697
        0x4043f7d3d8a06a8dL    # 39.93615253289054
        0x40443aee67629979L    # 40.460400508064545
        0x40447e8bcaba9e04L    # 40.98864111053629
        0x4044c2ac4b24b69dL    # 41.520882981230194
        0x4045075030e1373cL    # 42.05713473317016
        0x40454c77c3f50cabL    # 42.597404951718396
        0x404592234c2a3e29L    # 43.141702194811224
        0x4045d85311106d15L    # 43.6900349931913
        0x40461f0759fd5306L    # 44.24241185063697
        0x404666406e0d3e0eL    # 44.798841244188324
        0x4046adfe94238b52L    # 45.35933162437017
        0x4046f64212eb2003L    # 45.92389141541209
        0x40473f0b30d6e0b4L    # 46.49252901546552
        0x4047885a3422271aL    # 47.065252796817916
        0x4047d22f62d13639L    # 47.64207110610409
        0x40481c8b02b1acffL    # 48.22299226451468
        0x4048676d595af778L    # 48.808024568002054
        0x4048b2d6ac2ebe65L    # 49.3971762874833
        0x4048fec740595582L    # 49.9904556690408
        0x40494b3f5ad2283bL    # 50.587870934119984
        0x4049983f405c2519L    # 51.189430279724725
        0x4049e5c7358627c0L    # 51.79514187861014
        0x404a33d77eab618dL    # 52.40501387947288
        0x404a82705ff3c0f7L    # 53.0190544071392
        0x404ad1921d545781L    # 53.637271562750364
        0x404b213cfa8fbe81L    # 54.259673423945976
        0x404b71713b367a9aL    # 54.88626804504493
        0x404bc22f22a75de3L    # 55.517063457223934
        0x404c1376f40fe90dL    # 56.15206766869424
        0x404c6548f26cab1cL    # 56.79128866487574
        0x404cb7a56089a00fL    # 57.43473440856916
        0x404d0a8c81028e68L    # 58.08241284012621
        0x404d5dfe96436370L    # 58.734331877617365
        0x404db1fbe2888e90L    # 59.39049941699807
        0x404e0684a7df5b5dL    # 60.05092333227251
        0x404e5b9928264aa1L    # 60.715611475655585
        0x404eb139a50d6a71L    # 61.38457167773311
        0x404f07666016ad10L    # 62.057811747619894
        0x404f5e1f9a963eceL    # 62.7353394731159
        0x404fb56595b2db0bL    # 63.417162620860914
        0x4050069c49330fffL    # 64.10328893648692
        0x405032cc68be70e4L    # 64.79372614476921
        0x40505f4349cbbe28L    # 65.48848194977529
        0x40508c010c951223L    # 66.18756403501224
        0x4050b905d13e9baaL    # 66.89098006357258
        0x4050e651b7d6c597L    # 67.59873767827808
        0x405113e4e0565df1L    # 68.31084450182222
        0x405141bf6aa0bc9eL    # 69.02730813691093
        0x40516fe17683e997L    # 69.74813616640164
        0x40519e4b23b8c2ceL    # 70.47333615344107
        0x4051ccfc91e3217eL    # 71.20291564160104
        0x4051fbf5e091ff31L    # 71.93688215501312
        0x40522b372f3f9a53L    # 72.67524319850172
        0x40525ac09d519a4fL    # 73.41800625771542
        0x40528a924a193361L    # 74.16517879925733
        0x4052baac54d349eaL    # 74.9167682708136
        0x4052eb0edca8956eL    # 75.67278210128072
        0x40531bba00adc335L    # 76.43322770089146
        0x40534caddfe39879L    # 77.1981124613393
        0x40537dea9937144bL    # 77.96744375590167
        0x4053af704b81910dL    # 78.74122893956174
        0x4053e13f1588e598L    # 79.51947534912904
        0x4054135715ff8602L    # 80.30219030335869
        0x405445b86b84a40cL    # 81.08938110306934
        0x4054786334a44f3aL    # 81.88105503125999
        0x4054ab578fd79492L    # 82.67721935322541
        0x4054de959b849e0fL    # 83.4778813166706
        0x4055121d75fed1acL    # 84.28304815182372
        0x405545ef3d86f02fL    # 85.09272707154808
        0x40557a0b104b33a0L    # 85.90692527145302
        0x4055ae710c676d67L    # 86.72564993000343
        0x4055e3214fe52419L    # 87.54890820862819
        0x4056181bf8bbb106L    # 88.3767072518277
        0x40564d6124d05d6fL    # 89.2090541872801
        0x405682f0f1f67f71L    # 90.04595612594655
        0x4056b8cb7def969eL    # 90.88742016217518
        0x4056eef0e66b685dL    # 91.73345337380438
        0x4057256149081bfcL    # 92.58406282226491
        0x40575c1cc3525664L    # 93.43925555268066
        0x4057932372c555aeL    # 94.29903859396902
        0x4057ca7574cb0c4fL    # 95.16341895893969
        0x40580212e6bc3c09L    # 96.03240364439274
        0x405839fbe5e090aaL    # 96.9059996312159
        0x405872308f6eba68L    # 97.78421388448044
        0x4058aab1008c881eL    # 98.6670533535366
        0x4058e37d564f0129L    # 99.55452497210776
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private final a(DDD)Z
    .locals 0

    .prologue
    .line 1
    sub-double/2addr p3, p1

    .line 2
    invoke-direct {p0, p3, p4}, Lb0/h;->o(D)D

    .line 5
    move-result-wide p3

    .line 6
    sub-double/2addr p5, p1

    .line 7
    invoke-direct {p0, p5, p6}, Lb0/h;->o(D)D

    .line 10
    move-result-wide p1

    .line 11
    cmpg-double p1, p3, p1

    .line 13
    if-gez p1, :cond_0

    .line 15
    const/4 p1, 0x1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1
.end method

.method private final b(DD)I
    .locals 19

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-direct/range {p0 .. p4}, Lb0/h;->c(DD)[[D

    .line 6
    move-result-object v1

    .line 7
    const/4 v7, 0x0

    .line 8
    aget-object v2, v1, v7

    .line 10
    invoke-direct {v0, v2}, Lb0/h;->h([D)D

    .line 13
    move-result-wide v3

    .line 14
    const/4 v8, 0x1

    .line 15
    aget-object v1, v1, v8

    .line 17
    move v5, v7

    .line 18
    :goto_0
    const/4 v6, 0x3

    .line 19
    if-ge v5, v6, :cond_5

    .line 21
    aget-wide v9, v2, v5

    .line 23
    aget-wide v11, v1, v5

    .line 25
    cmpg-double v6, v9, v11

    .line 27
    if-nez v6, :cond_0

    .line 29
    move/from16 v16, v5

    .line 31
    goto/16 :goto_5

    .line 33
    :cond_0
    cmpg-double v6, v9, v11

    .line 35
    if-gez v6, :cond_1

    .line 37
    invoke-direct {v0, v9, v10}, Lb0/h;->r(D)D

    .line 40
    move-result-wide v9

    .line 41
    invoke-direct {v0, v9, v10}, Lb0/h;->f(D)I

    .line 44
    move-result v6

    .line 45
    aget-wide v9, v1, v5

    .line 47
    invoke-direct {v0, v9, v10}, Lb0/h;->r(D)D

    .line 50
    move-result-wide v9

    .line 51
    invoke-direct {v0, v9, v10}, Lb0/h;->e(D)I

    .line 54
    move-result v9

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    invoke-direct {v0, v9, v10}, Lb0/h;->r(D)D

    .line 59
    move-result-wide v9

    .line 60
    invoke-direct {v0, v9, v10}, Lb0/h;->e(D)I

    .line 63
    move-result v6

    .line 64
    aget-wide v9, v1, v5

    .line 66
    invoke-direct {v0, v9, v10}, Lb0/h;->r(D)D

    .line 69
    move-result-wide v9

    .line 70
    invoke-direct {v0, v9, v10}, Lb0/h;->f(D)I

    .line 73
    move-result v9

    .line 74
    :goto_1
    move v11, v6

    .line 75
    move v13, v7

    .line 76
    move v12, v9

    .line 77
    move-wide v9, v3

    .line 78
    move-object v4, v1

    .line 79
    move-object v1, v2

    .line 80
    :goto_2
    const/16 v2, 0x8

    .line 82
    if-ge v13, v2, :cond_2

    .line 84
    sub-int v2, v12, v11

    .line 86
    int-to-double v2, v2

    .line 87
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(D)D

    .line 90
    move-result-wide v2

    .line 91
    const-wide/high16 v14, 0x3ff0000000000000L    # 1.0

    .line 93
    cmpg-double v2, v2, v14

    .line 95
    if-gtz v2, :cond_3

    .line 97
    :cond_2
    move-object/from16 v17, v1

    .line 99
    move-object/from16 v18, v4

    .line 101
    move/from16 v16, v5

    .line 103
    move-wide v1, v9

    .line 104
    goto :goto_4

    .line 105
    :cond_3
    add-int v2, v11, v12

    .line 107
    int-to-double v2, v2

    .line 108
    const-wide/high16 v14, 0x4000000000000000L    # 2.0

    .line 110
    div-double/2addr v2, v14

    .line 111
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 114
    move-result-wide v2

    .line 115
    double-to-int v14, v2

    .line 116
    sget-object v2, Lb0/h;->e:[D

    .line 118
    aget-wide v15, v2, v14

    .line 120
    move-wide v2, v15

    .line 121
    invoke-direct/range {v0 .. v5}, Lb0/h;->p([DD[DI)[D

    .line 124
    move-result-object v15

    .line 125
    move-object/from16 v17, v1

    .line 127
    move-object/from16 v18, v4

    .line 129
    move/from16 v16, v5

    .line 131
    invoke-direct {v0, v15}, Lb0/h;->h([D)D

    .line 134
    move-result-wide v5

    .line 135
    move-wide/from16 v3, p3

    .line 137
    move-wide v1, v9

    .line 138
    invoke-direct/range {v0 .. v6}, Lb0/h;->a(DDD)Z

    .line 141
    move-result v9

    .line 142
    if-eqz v9, :cond_4

    .line 144
    move-wide v9, v1

    .line 145
    move v12, v14

    .line 146
    move-object v4, v15

    .line 147
    move-object/from16 v1, v17

    .line 149
    goto :goto_3

    .line 150
    :cond_4
    move-wide v9, v5

    .line 151
    move v11, v14

    .line 152
    move-object v1, v15

    .line 153
    move-object/from16 v4, v18

    .line 155
    :goto_3
    add-int/lit8 v13, v13, 0x1

    .line 157
    move-object/from16 v0, p0

    .line 159
    move/from16 v5, v16

    .line 161
    goto :goto_2

    .line 162
    :goto_4
    move-wide v3, v1

    .line 163
    move-object/from16 v2, v17

    .line 165
    move-object/from16 v1, v18

    .line 167
    :goto_5
    add-int/lit8 v5, v16, 0x1

    .line 169
    move-object/from16 v0, p0

    .line 171
    goto/16 :goto_0

    .line 173
    :cond_5
    sget-object v9, Lb0/b;->a:Lb0/b;

    .line 175
    aget-wide v3, v2, v7

    .line 177
    aget-wide v5, v1, v7

    .line 179
    add-double/2addr v3, v5

    .line 180
    const/4 v0, 0x2

    .line 181
    int-to-double v5, v0

    .line 182
    div-double v10, v3, v5

    .line 184
    aget-wide v3, v2, v8

    .line 186
    aget-wide v7, v1, v8

    .line 188
    add-double/2addr v3, v7

    .line 189
    div-double v12, v3, v5

    .line 191
    aget-wide v3, v2, v0

    .line 193
    aget-wide v0, v1, v0

    .line 195
    add-double/2addr v3, v0

    .line 196
    div-double v14, v3, v5

    .line 198
    invoke-virtual/range {v9 .. v15}, Lb0/b;->a(DDD)I

    .line 201
    move-result v0

    .line 202
    return v0
.end method

.method private final c(DD)[[D
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/4 v1, 0x3

    .line 4
    new-array v1, v1, [D

    .line 6
    const/4 v7, 0x0

    .line 7
    const-wide/high16 v2, -0x4010000000000000L    # -1.0

    .line 9
    aput-wide v2, v1, v7

    .line 11
    const/4 v8, 0x1

    .line 12
    aput-wide v2, v1, v8

    .line 14
    const/4 v4, 0x2

    .line 15
    aput-wide v2, v1, v4

    .line 17
    const-wide/16 v9, 0x0

    .line 19
    move-object v11, v1

    .line 20
    move-object v12, v11

    .line 21
    move v13, v7

    .line 22
    move v14, v13

    .line 23
    move v15, v8

    .line 24
    move-wide v1, v9

    .line 25
    move-wide v5, v1

    .line 26
    :goto_0
    const/16 v3, 0xc

    .line 28
    if-ge v13, v3, :cond_5

    .line 30
    move-wide/from16 v3, p1

    .line 32
    move/from16 v16, v7

    .line 34
    invoke-direct {v0, v3, v4, v13}, Lb0/h;->m(DI)[D

    .line 37
    move-result-object v7

    .line 38
    aget-wide v17, v7, v16

    .line 40
    cmpg-double v17, v17, v9

    .line 42
    if-gez v17, :cond_0

    .line 44
    move-wide/from16 v18, v5

    .line 46
    goto :goto_2

    .line 47
    :cond_0
    invoke-direct {v0, v7}, Lb0/h;->h([D)D

    .line 50
    move-result-wide v3

    .line 51
    if-nez v14, :cond_1

    .line 53
    move-wide v1, v3

    .line 54
    move-wide v5, v1

    .line 55
    move-object v11, v7

    .line 56
    move-object v12, v11

    .line 57
    move v14, v8

    .line 58
    goto :goto_4

    .line 59
    :cond_1
    if-nez v15, :cond_3

    .line 61
    invoke-direct/range {v0 .. v6}, Lb0/h;->a(DDD)Z

    .line 64
    move-result v17

    .line 65
    move-wide/from16 v18, v5

    .line 67
    if-eqz v17, :cond_2

    .line 69
    :goto_1
    move-object/from16 v0, p0

    .line 71
    move-wide v5, v3

    .line 72
    move-wide/from16 v3, p3

    .line 74
    goto :goto_3

    .line 75
    :cond_2
    :goto_2
    move-wide/from16 v5, v18

    .line 77
    goto :goto_4

    .line 78
    :cond_3
    move-wide/from16 v18, v5

    .line 80
    goto :goto_1

    .line 81
    :goto_3
    invoke-direct/range {v0 .. v6}, Lb0/h;->a(DDD)Z

    .line 84
    move-result v15

    .line 85
    move-wide v3, v5

    .line 86
    if-eqz v15, :cond_4

    .line 88
    move-wide v5, v3

    .line 89
    move-object v12, v7

    .line 90
    move/from16 v15, v16

    .line 92
    goto :goto_4

    .line 93
    :cond_4
    move-wide v1, v3

    .line 94
    move-object v11, v7

    .line 95
    move/from16 v15, v16

    .line 97
    goto :goto_2

    .line 98
    :goto_4
    add-int/lit8 v13, v13, 0x1

    .line 100
    move-object/from16 v0, p0

    .line 102
    move/from16 v7, v16

    .line 104
    goto :goto_0

    .line 105
    :cond_5
    filled-new-array {v11, v12}, [[D

    .line 108
    move-result-object v0

    .line 109
    return-object v0
.end method

.method private final d(D)D
    .locals 4

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Math;->abs(D)D

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x3fdae147ae147ae1L    # 0.42

    .line 10
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 13
    move-result-wide v0

    .line 14
    sget-object v2, Lb0/b;->a:Lb0/b;

    .line 16
    invoke-virtual {v2, p1, p2}, Lb0/b;->n(D)I

    .line 19
    move-result p1

    .line 20
    int-to-double p1, p1

    .line 21
    const-wide/high16 v2, 0x4079000000000000L    # 400.0

    .line 23
    mul-double/2addr p1, v2

    .line 24
    mul-double/2addr p1, v0

    .line 25
    const-wide v2, 0x403b2147ae147ae1L    # 27.13

    .line 30
    add-double/2addr v0, v2

    .line 31
    div-double/2addr p1, v0

    .line 32
    return-wide p1
.end method

.method private final e(D)I
    .locals 2

    .prologue
    .line 1
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 3
    sub-double/2addr p1, v0

    .line 4
    invoke-static {p1, p2}, Ljava/lang/Math;->ceil(D)D

    .line 7
    move-result-wide p1

    .line 8
    double-to-int p1, p1

    .line 9
    return p1
.end method

.method private final f(D)I
    .locals 2

    .prologue
    .line 1
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 3
    sub-double/2addr p1, v0

    .line 4
    invoke-static {p1, p2}, Ljava/lang/Math;->floor(D)D

    .line 7
    move-result-wide p1

    .line 8
    double-to-int p1, p1

    .line 9
    return p1
.end method

.method private final g(DDD)I
    .locals 36

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-static/range {p5 .. p6}, Ljava/lang/Math;->sqrt(D)D

    .line 6
    move-result-wide v1

    .line 7
    const-wide/high16 v3, 0x4026000000000000L    # 11.0

    .line 9
    mul-double/2addr v1, v3

    .line 10
    sget-object v3, Lb0/d;->k:Lb0/d$a;

    .line 12
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Lb0/d;->a()Lb0/d;

    .line 18
    move-result-object v3

    .line 19
    const/4 v4, 0x1

    .line 20
    int-to-double v5, v4

    .line 21
    invoke-virtual {v3}, Lb0/d;->f()F

    .line 24
    move-result v7

    .line 25
    float-to-double v7, v7

    .line 26
    const-wide v9, 0x3fd28f5c28f5c28fL    # 0.29

    .line 31
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 34
    move-result-wide v7

    .line 35
    const-wide v9, 0x3ffa3d70a3d70a3dL    # 1.64

    .line 40
    sub-double/2addr v9, v7

    .line 41
    const-wide v7, 0x3fe75c28f5c28f5cL    # 0.73

    .line 46
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 49
    move-result-wide v7

    .line 50
    div-double/2addr v5, v7

    .line 51
    const-wide/high16 v7, 0x4000000000000000L    # 2.0

    .line 53
    add-double v7, p1, v7

    .line 55
    invoke-static {v7, v8}, Ljava/lang/Math;->cos(D)D

    .line 58
    move-result-wide v7

    .line 59
    const-wide v9, 0x400e666666666666L    # 3.8

    .line 64
    add-double/2addr v7, v9

    .line 65
    const-wide/high16 v9, 0x3fd0000000000000L    # 0.25

    .line 67
    mul-double/2addr v7, v9

    .line 68
    const-wide v9, 0x40ae0c4ec4ec4ec5L    # 3846.153846153846

    .line 73
    mul-double/2addr v7, v9

    .line 74
    invoke-virtual {v3}, Lb0/d;->h()F

    .line 77
    move-result v9

    .line 78
    float-to-double v9, v9

    .line 79
    mul-double/2addr v7, v9

    .line 80
    invoke-virtual {v3}, Lb0/d;->i()F

    .line 83
    move-result v9

    .line 84
    float-to-double v9, v9

    .line 85
    mul-double/2addr v7, v9

    .line 86
    invoke-static/range {p1 .. p2}, Ljava/lang/Math;->sin(D)D

    .line 89
    move-result-wide v9

    .line 90
    invoke-static/range {p1 .. p2}, Ljava/lang/Math;->cos(D)D

    .line 93
    move-result-wide v15

    .line 94
    const/16 v19, 0x0

    .line 96
    move/from16 v11, v19

    .line 98
    :goto_0
    const/4 v12, 0x5

    .line 99
    if-ge v11, v12, :cond_7

    .line 101
    const-wide/high16 v12, 0x4059000000000000L    # 100.0

    .line 103
    div-double v12, v1, v12

    .line 105
    const-wide/16 v20, 0x0

    .line 107
    cmpg-double v14, p3, v20

    .line 109
    if-nez v14, :cond_0

    .line 111
    goto :goto_1

    .line 112
    :cond_0
    cmpg-double v14, v1, v20

    .line 114
    if-nez v14, :cond_1

    .line 116
    :goto_1
    move-wide/from16 v17, v20

    .line 118
    :goto_2
    move/from16 v22, v4

    .line 120
    move-wide/from16 v23, v5

    .line 122
    goto :goto_3

    .line 123
    :cond_1
    invoke-static {v12, v13}, Ljava/lang/Math;->sqrt(D)D

    .line 126
    move-result-wide v17

    .line 127
    div-double v17, p3, v17

    .line 129
    goto :goto_2

    .line 130
    :goto_3
    mul-double v4, v17, v23

    .line 132
    move-wide/from16 p1, v1

    .line 134
    const-wide v1, 0x3ff1c71c71c71c72L    # 1.1111111111111112

    .line 139
    invoke-static {v4, v5, v1, v2}, Ljava/lang/Math;->pow(DD)D

    .line 142
    move-result-wide v1

    .line 143
    invoke-virtual {v3}, Lb0/d;->c()F

    .line 146
    move-result v4

    .line 147
    float-to-double v4, v4

    .line 148
    const-wide/high16 v17, 0x3ff0000000000000L    # 1.0

    .line 150
    div-double v17, v17, v4

    .line 152
    invoke-virtual {v3}, Lb0/d;->k()F

    .line 155
    move-result v4

    .line 156
    float-to-double v4, v4

    .line 157
    div-double v4, v17, v4

    .line 159
    invoke-virtual {v3}, Lb0/d;->b()F

    .line 162
    move-result v6

    .line 163
    move-wide/from16 v17, v1

    .line 165
    float-to-double v1, v6

    .line 166
    invoke-static {v12, v13, v4, v5}, Ljava/lang/Math;->pow(DD)D

    .line 169
    move-result-wide v4

    .line 170
    mul-double/2addr v4, v1

    .line 171
    invoke-virtual {v3}, Lb0/d;->g()F

    .line 174
    move-result v1

    .line 175
    float-to-double v1, v1

    .line 176
    div-double/2addr v4, v1

    .line 177
    const-wide v1, 0x3fd3851eb851eb85L    # 0.305

    .line 182
    add-double/2addr v1, v4

    .line 183
    const-wide/high16 v12, 0x4037000000000000L    # 23.0

    .line 185
    mul-double/2addr v1, v12

    .line 186
    mul-double v1, v1, v17

    .line 188
    mul-double/2addr v12, v7

    .line 189
    const/16 v6, 0xb

    .line 191
    move-wide/from16 v25, v1

    .line 193
    int-to-double v1, v6

    .line 194
    move-wide/from16 v34, v17

    .line 196
    move-wide/from16 v17, v12

    .line 198
    move-wide/from16 v13, v34

    .line 200
    move-wide/from16 v34, v1

    .line 202
    move v1, v11

    .line 203
    move-wide/from16 v11, v34

    .line 205
    invoke-static/range {v11 .. v18}, Lb0/g;->a(DDDD)D

    .line 208
    move-result-wide v11

    .line 209
    const-wide/high16 v17, 0x405b000000000000L    # 108.0

    .line 211
    mul-double v13, v13, v17

    .line 213
    mul-double/2addr v13, v9

    .line 214
    add-double/2addr v13, v11

    .line 215
    div-double v11, v25, v13

    .line 217
    mul-double v13, v11, v15

    .line 219
    mul-double v25, v11, v9

    .line 221
    const-wide v11, 0x407cc00000000000L    # 460.0

    .line 226
    mul-double/2addr v4, v11

    .line 227
    const-wide v11, 0x407c300000000000L    # 451.0

    .line 232
    mul-double/2addr v11, v13

    .line 233
    add-double/2addr v11, v4

    .line 234
    const-wide/high16 v17, 0x4072000000000000L    # 288.0

    .line 236
    mul-double v17, v17, v25

    .line 238
    add-double v17, v17, v11

    .line 240
    const-wide v31, 0x4095ec0000000000L    # 1403.0

    .line 245
    div-double v11, v17, v31

    .line 247
    const-wide v17, 0x408bd80000000000L    # 891.0

    .line 252
    mul-double v17, v17, v13

    .line 254
    sub-double v29, v4, v17

    .line 256
    const-wide v27, 0x4070500000000000L    # 261.0

    .line 261
    move-object v6, v3

    .line 262
    invoke-static/range {v25 .. v32}, Landroidx/compose/animation/core/o2;->a(DDDD)D

    .line 265
    move-result-wide v2

    .line 266
    const-wide v17, 0x406b800000000000L    # 220.0

    .line 271
    mul-double v13, v13, v17

    .line 273
    sub-double v29, v4, v13

    .line 275
    const-wide v27, 0x40b89c0000000000L    # 6300.0

    .line 280
    invoke-static/range {v25 .. v32}, Landroidx/compose/animation/core/o2;->a(DDDD)D

    .line 283
    move-result-wide v4

    .line 284
    invoke-direct {v0, v11, v12}, Lb0/h;->j(D)D

    .line 287
    move-result-wide v11

    .line 288
    invoke-direct {v0, v2, v3}, Lb0/h;->j(D)D

    .line 291
    move-result-wide v2

    .line 292
    invoke-direct {v0, v4, v5}, Lb0/h;->j(D)D

    .line 295
    move-result-wide v4

    .line 296
    sget-object v13, Lb0/h;->c:[[D

    .line 298
    aget-object v14, v13, v19

    .line 300
    aget-wide v17, v14, v19

    .line 302
    mul-double v17, v17, v11

    .line 304
    aget-wide v25, v14, v22

    .line 306
    mul-double v25, v25, v2

    .line 308
    add-double v25, v25, v17

    .line 310
    const/4 v0, 0x2

    .line 311
    aget-wide v17, v14, v0

    .line 313
    mul-double v17, v17, v4

    .line 315
    add-double v28, v17, v25

    .line 317
    aget-object v14, v13, v22

    .line 319
    aget-wide v17, v14, v19

    .line 321
    mul-double v17, v17, v11

    .line 323
    aget-wide v25, v14, v22

    .line 325
    mul-double v25, v25, v2

    .line 327
    add-double v25, v25, v17

    .line 329
    aget-wide v17, v14, v0

    .line 331
    mul-double v17, v17, v4

    .line 333
    add-double v30, v17, v25

    .line 335
    aget-object v13, v13, v0

    .line 337
    aget-wide v17, v13, v19

    .line 339
    mul-double v11, v11, v17

    .line 341
    aget-wide v17, v13, v22

    .line 343
    mul-double v2, v2, v17

    .line 345
    add-double/2addr v2, v11

    .line 346
    aget-wide v11, v13, v0

    .line 348
    mul-double/2addr v4, v11

    .line 349
    add-double v32, v4, v2

    .line 351
    cmpg-double v2, v28, v20

    .line 353
    if-ltz v2, :cond_7

    .line 355
    cmpg-double v2, v30, v20

    .line 357
    if-ltz v2, :cond_7

    .line 359
    cmpg-double v2, v32, v20

    .line 361
    if-gez v2, :cond_2

    .line 363
    goto :goto_5

    .line 364
    :cond_2
    sget-object v2, Lb0/h;->d:[D

    .line 366
    aget-wide v3, v2, v19

    .line 368
    aget-wide v11, v2, v22

    .line 370
    aget-wide v13, v2, v0

    .line 372
    mul-double v3, v3, v28

    .line 374
    mul-double v11, v11, v30

    .line 376
    add-double/2addr v11, v3

    .line 377
    mul-double v13, v13, v32

    .line 379
    add-double/2addr v13, v11

    .line 380
    cmpg-double v2, v13, v20

    .line 382
    if-gtz v2, :cond_3

    .line 384
    return v19

    .line 385
    :cond_3
    const/4 v2, 0x4

    .line 386
    if-eq v1, v2, :cond_5

    .line 388
    sub-double v2, v13, p5

    .line 390
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(D)D

    .line 393
    move-result-wide v4

    .line 394
    const-wide v11, 0x3f60624dd2f1a9fcL    # 0.002

    .line 399
    cmpg-double v4, v4, v11

    .line 401
    if-gez v4, :cond_4

    .line 403
    goto :goto_4

    .line 404
    :cond_4
    mul-double v2, v2, p1

    .line 406
    int-to-double v4, v0

    .line 407
    mul-double/2addr v4, v13

    .line 408
    div-double/2addr v2, v4

    .line 409
    sub-double v2, p1, v2

    .line 411
    add-int/lit8 v11, v1, 0x1

    .line 413
    move-object/from16 v0, p0

    .line 415
    move-wide v1, v2

    .line 416
    move-object v3, v6

    .line 417
    move/from16 v4, v22

    .line 419
    move-wide/from16 v5, v23

    .line 421
    goto/16 :goto_0

    .line 423
    :cond_5
    :goto_4
    const-wide v0, 0x405900a3d70a3d71L    # 100.01

    .line 428
    cmpl-double v2, v28, v0

    .line 430
    if-gtz v2, :cond_7

    .line 432
    cmpl-double v2, v30, v0

    .line 434
    if-gtz v2, :cond_7

    .line 436
    cmpl-double v0, v32, v0

    .line 438
    if-lez v0, :cond_6

    .line 440
    goto :goto_5

    .line 441
    :cond_6
    sget-object v27, Lb0/b;->a:Lb0/b;

    .line 443
    invoke-virtual/range {v27 .. v33}, Lb0/b;->a(DDD)I

    .line 446
    move-result v0

    .line 447
    return v0

    .line 448
    :cond_7
    :goto_5
    return v19
.end method

.method private final h([D)D
    .locals 23

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-object v1, Lb0/h;->b:[[D

    .line 5
    const/4 v2, 0x0

    .line 6
    aget-wide v3, p1, v2

    .line 8
    aget-object v5, v1, v2

    .line 10
    aget-wide v6, v5, v2

    .line 12
    mul-double/2addr v6, v3

    .line 13
    const/4 v8, 0x1

    .line 14
    aget-wide v9, p1, v8

    .line 16
    aget-wide v11, v5, v8

    .line 18
    mul-double/2addr v11, v9

    .line 19
    add-double/2addr v11, v6

    .line 20
    const/4 v6, 0x2

    .line 21
    aget-wide v13, p1, v6

    .line 23
    aget-wide v15, v5, v6

    .line 25
    mul-double/2addr v15, v13

    .line 26
    add-double/2addr v11, v15

    .line 27
    aget-object v5, v1, v8

    .line 29
    aget-wide v15, v5, v2

    .line 31
    mul-double/2addr v15, v3

    .line 32
    aget-wide v17, v5, v8

    .line 34
    mul-double v17, v17, v9

    .line 36
    add-double v17, v17, v15

    .line 38
    aget-wide v15, v5, v6

    .line 40
    mul-double/2addr v15, v13

    .line 41
    move v5, v2

    .line 42
    move-wide/from16 v19, v3

    .line 44
    add-double v2, v15, v17

    .line 46
    aget-object v1, v1, v6

    .line 48
    aget-wide v4, v1, v5

    .line 50
    mul-double v4, v4, v19

    .line 52
    aget-wide v7, v1, v8

    .line 54
    mul-double/2addr v9, v7

    .line 55
    add-double/2addr v9, v4

    .line 56
    aget-wide v4, v1, v6

    .line 58
    mul-double/2addr v13, v4

    .line 59
    add-double/2addr v13, v9

    .line 60
    invoke-direct {v0, v11, v12}, Lb0/h;->d(D)D

    .line 63
    move-result-wide v4

    .line 64
    invoke-direct {v0, v2, v3}, Lb0/h;->d(D)D

    .line 67
    move-result-wide v1

    .line 68
    invoke-direct {v0, v13, v14}, Lb0/h;->d(D)D

    .line 71
    move-result-wide v15

    .line 72
    const-wide/high16 v6, 0x4026000000000000L    # 11.0

    .line 74
    mul-double v8, v4, v6

    .line 76
    const-wide/high16 v10, -0x3fd8000000000000L    # -12.0

    .line 78
    mul-double/2addr v10, v1

    .line 79
    add-double/2addr v10, v8

    .line 80
    add-double/2addr v10, v15

    .line 81
    div-double/2addr v10, v6

    .line 82
    add-double v19, v4, v1

    .line 84
    const-wide/high16 v17, 0x4000000000000000L    # 2.0

    .line 86
    const-wide/high16 v21, 0x4022000000000000L    # 9.0

    .line 88
    invoke-static/range {v15 .. v22}, Landroidx/compose/animation/core/o2;->a(DDDD)D

    .line 91
    move-result-wide v1

    .line 92
    invoke-static {v1, v2, v10, v11}, Ljava/lang/Math;->atan2(DD)D

    .line 95
    move-result-wide v1

    .line 96
    return-wide v1
.end method

.method private final i(DDD)D
    .locals 1

    .prologue
    .line 1
    cmpg-double v0, p5, p1

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-wide p5

    .line 6
    :cond_0
    sub-double/2addr p3, p1

    .line 7
    sub-double/2addr p5, p1

    .line 8
    div-double/2addr p3, p5

    .line 9
    return-wide p3
.end method

.method private final j(D)D
    .locals 6

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Math;->abs(D)D

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x403b2147ae147ae1L    # 27.13

    .line 10
    mul-double/2addr v2, v0

    .line 11
    const-wide/high16 v4, 0x4079000000000000L    # 400.0

    .line 13
    sub-double/2addr v4, v0

    .line 14
    div-double/2addr v2, v4

    .line 15
    const-wide/16 v0, 0x0

    .line 17
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(DD)D

    .line 20
    move-result-wide v0

    .line 21
    sget-object v2, Lb0/b;->a:Lb0/b;

    .line 23
    invoke-virtual {v2, p1, p2}, Lb0/b;->n(D)I

    .line 26
    move-result p1

    .line 27
    int-to-double p1, p1

    .line 28
    const-wide v2, 0x40030c30c30c30c3L    # 2.380952380952381

    .line 33
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 36
    move-result-wide v0

    .line 37
    mul-double/2addr v0, p1

    .line 38
    return-wide v0
.end method

.method private final k(D)Z
    .locals 4

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmpg-double v0, v0, p1

    .line 5
    const/4 v1, 0x0

    .line 6
    if-gtz v0, :cond_0

    .line 8
    const-wide/high16 v2, 0x4059000000000000L    # 100.0

    .line 10
    cmpg-double p1, p1, v2

    .line 12
    if-gtz p1, :cond_0

    .line 14
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_0
    return v1
.end method

.method private final l([DD[D)[D
    .locals 15

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    aget-wide v3, p1, v0

    .line 4
    aget-wide v1, p4, v0

    .line 6
    move-wide v7, v3

    .line 7
    move-wide/from16 v5, p2

    .line 9
    invoke-static/range {v1 .. v8}, Lb0/f;->a(DDDD)D

    .line 12
    move-result-wide v1

    .line 13
    const/4 v11, 0x1

    .line 14
    aget-wide v5, p1, v11

    .line 16
    aget-wide v3, p4, v11

    .line 18
    move-wide v9, v5

    .line 19
    move-wide/from16 v7, p2

    .line 21
    invoke-static/range {v3 .. v10}, Lb0/f;->a(DDDD)D

    .line 24
    move-result-wide v12

    .line 25
    const/4 v14, 0x2

    .line 26
    aget-wide v5, p1, v14

    .line 28
    aget-wide v3, p4, v14

    .line 30
    move-wide v9, v5

    .line 31
    invoke-static/range {v3 .. v10}, Lb0/f;->a(DDDD)D

    .line 34
    move-result-wide v3

    .line 35
    const/4 v5, 0x3

    .line 36
    new-array v5, v5, [D

    .line 38
    aput-wide v1, v5, v0

    .line 40
    aput-wide v12, v5, v11

    .line 42
    aput-wide v3, v5, v14

    .line 44
    return-object v5
.end method

.method private final m(DI)[D
    .locals 26

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p3

    .line 5
    sget-object v2, Lb0/h;->d:[D

    .line 7
    const/4 v3, 0x0

    .line 8
    aget-wide v10, v2, v3

    .line 10
    const/4 v12, 0x1

    .line 11
    aget-wide v15, v2, v12

    .line 13
    const/16 v21, 0x2

    .line 15
    aget-wide v19, v2, v21

    .line 17
    rem-int/lit8 v2, v1, 0x4

    .line 19
    const-wide/high16 v4, 0x4059000000000000L    # 100.0

    .line 21
    const-wide/16 v6, 0x0

    .line 23
    if-gt v2, v12, :cond_0

    .line 25
    move-wide v13, v6

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-wide v13, v4

    .line 28
    :goto_0
    rem-int/lit8 v2, v1, 0x2

    .line 30
    if-nez v2, :cond_1

    .line 32
    move-wide v4, v6

    .line 33
    :cond_1
    const/4 v2, 0x3

    .line 34
    const-wide/high16 v22, -0x4010000000000000L    # -1.0

    .line 36
    const/4 v6, 0x4

    .line 37
    if-ge v1, v6, :cond_3

    .line 39
    mul-double/2addr v15, v13

    .line 40
    sub-double v8, p1, v15

    .line 42
    move-wide/from16 v6, v19

    .line 44
    invoke-static/range {v4 .. v11}, Landroidx/compose/animation/core/o2;->a(DDDD)D

    .line 47
    move-result-wide v6

    .line 48
    invoke-direct {v0, v6, v7}, Lb0/h;->k(D)Z

    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_2

    .line 54
    new-array v1, v2, [D

    .line 56
    aput-wide v6, v1, v3

    .line 58
    aput-wide v13, v1, v12

    .line 60
    aput-wide v4, v1, v21

    .line 62
    return-object v1

    .line 63
    :cond_2
    new-array v1, v2, [D

    .line 65
    aput-wide v22, v1, v3

    .line 67
    aput-wide v22, v1, v12

    .line 69
    aput-wide v22, v1, v21

    .line 71
    return-object v1

    .line 72
    :cond_3
    const/16 v6, 0x8

    .line 74
    if-ge v1, v6, :cond_5

    .line 76
    mul-double v6, v4, v10

    .line 78
    sub-double v17, p1, v6

    .line 80
    move-wide/from16 v24, v19

    .line 82
    move-wide/from16 v19, v15

    .line 84
    move-wide/from16 v15, v24

    .line 86
    invoke-static/range {v13 .. v20}, Landroidx/compose/animation/core/o2;->a(DDDD)D

    .line 89
    move-result-wide v6

    .line 90
    move-wide v8, v13

    .line 91
    invoke-direct {v0, v6, v7}, Lb0/h;->k(D)Z

    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_4

    .line 97
    new-array v1, v2, [D

    .line 99
    aput-wide v4, v1, v3

    .line 101
    aput-wide v6, v1, v12

    .line 103
    aput-wide v8, v1, v21

    .line 105
    return-object v1

    .line 106
    :cond_4
    new-array v1, v2, [D

    .line 108
    aput-wide v22, v1, v3

    .line 110
    aput-wide v22, v1, v12

    .line 112
    aput-wide v22, v1, v21

    .line 114
    return-object v1

    .line 115
    :cond_5
    move-wide v8, v13

    .line 116
    mul-double v13, v8, v10

    .line 118
    sub-double v17, p1, v13

    .line 120
    move-wide v13, v4

    .line 121
    invoke-static/range {v13 .. v20}, Landroidx/compose/animation/core/o2;->a(DDDD)D

    .line 124
    move-result-wide v4

    .line 125
    invoke-direct {v0, v4, v5}, Lb0/h;->k(D)Z

    .line 128
    move-result v1

    .line 129
    if-eqz v1, :cond_6

    .line 131
    new-array v1, v2, [D

    .line 133
    aput-wide v8, v1, v3

    .line 135
    aput-wide v13, v1, v12

    .line 137
    aput-wide v4, v1, v21

    .line 139
    return-object v1

    .line 140
    :cond_6
    new-array v1, v2, [D

    .line 142
    aput-wide v22, v1, v3

    .line 144
    aput-wide v22, v1, v12

    .line 146
    aput-wide v22, v1, v21

    .line 148
    return-object v1
.end method

.method private final n(D)D
    .locals 4

    .prologue
    .line 1
    const-wide v0, 0x4076800000000000L    # 360.0

    .line 6
    rem-double/2addr p1, v0

    .line 7
    const-wide/16 v2, 0x0

    .line 9
    cmpg-double v2, p1, v2

    .line 11
    if-gez v2, :cond_0

    .line 13
    add-double/2addr p1, v0

    .line 14
    :cond_0
    return-wide p1
.end method

.method private final o(D)D
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0x403921fb54442d18L    # 25.132741228718345

    .line 6
    add-double/2addr p1, v0

    .line 7
    const-wide v0, 0x401921fb54442d18L    # 6.283185307179586

    .line 12
    rem-double/2addr p1, v0

    .line 13
    return-wide p1
.end method

.method private final p([DD[DI)[D
    .locals 7

    .prologue
    .line 1
    aget-wide v1, p1, p5

    .line 3
    aget-wide v5, p4, p5

    .line 5
    move-object v0, p0

    .line 6
    move-wide v3, p2

    .line 7
    invoke-direct/range {v0 .. v6}, Lb0/h;->i(DDD)D

    .line 10
    move-result-wide p2

    .line 11
    invoke-direct {p0, p1, p2, p3, p4}, Lb0/h;->l([DD[D)[D

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method private final r(D)D
    .locals 2

    .prologue
    .line 1
    const-wide/high16 v0, 0x4059000000000000L    # 100.0

    .line 3
    div-double/2addr p1, v0

    .line 4
    const-wide v0, 0x3f69a5c37387b719L    # 0.0031308

    .line 9
    cmpg-double v0, p1, v0

    .line 11
    if-gtz v0, :cond_0

    .line 13
    const-wide v0, 0x4029d70a3d70a3d7L    # 12.92

    .line 18
    mul-double/2addr p1, v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-wide v0, 0x3fdaaaaaaaaaaaabL    # 0.4166666666666667

    .line 25
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->pow(DD)D

    .line 28
    move-result-wide p1

    .line 29
    const-wide v0, 0x3ff0e147ae147ae1L    # 1.055

    .line 34
    mul-double/2addr p1, v0

    .line 35
    const-wide v0, 0x3fac28f5c28f5c29L    # 0.055

    .line 40
    sub-double/2addr p1, v0

    .line 41
    :goto_0
    const/16 v0, 0xff

    .line 43
    int-to-double v0, v0

    .line 44
    mul-double/2addr p1, v0

    .line 45
    return-wide p1
.end method


# virtual methods
.method public final q(DDD)I
    .locals 7

    .prologue
    .line 1
    const-wide v0, 0x3f1a36e2eb1c432dL    # 1.0E-4

    .line 6
    cmpg-double v2, p3, v0

    .line 8
    if-ltz v2, :cond_0

    .line 10
    cmpg-double v0, p5, v0

    .line 12
    if-ltz v0, :cond_0

    .line 14
    const-wide v0, 0x4058fffe5c91d14eL    # 99.9999

    .line 19
    cmpl-double v0, p5, v0

    .line 21
    if-lez v0, :cond_1

    .line 23
    :cond_0
    move-object v0, p0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-direct {p0, p1, p2}, Lb0/h;->n(D)D

    .line 28
    move-result-wide p1

    .line 29
    invoke-static {p1, p2}, Ljava/lang/Math;->toRadians(D)D

    .line 32
    move-result-wide v1

    .line 33
    sget-object p1, Lb0/b;->a:Lb0/b;

    .line 35
    invoke-virtual {p1, p5, p6}, Lb0/b;->q(D)D

    .line 38
    move-result-wide v5

    .line 39
    move-object v0, p0

    .line 40
    move-wide v3, p3

    .line 41
    invoke-direct/range {v0 .. v6}, Lb0/h;->g(DDD)I

    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 47
    return p1

    .line 48
    :cond_2
    invoke-direct {p0, v5, v6, v1, v2}, Lb0/h;->b(DD)I

    .line 51
    move-result p1

    .line 52
    return p1

    .line 53
    :goto_0
    sget-object p1, Lb0/b;->a:Lb0/b;

    .line 55
    invoke-virtual {p1, p5, p6}, Lb0/b;->b(D)I

    .line 58
    move-result p1

    .line 59
    return p1
.end method
