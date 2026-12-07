.class public abstract enum Lnet/time4j/calendar/f0$d;
.super Ljava/lang/Enum;
.source "Nengo.java"

# interfaces
.implements Lnet/time4j/engine/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/calendar/f0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4409
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/calendar/f0$d;",
        ">;",
        "Lnet/time4j/engine/o<",
        "Lnet/time4j/calendar/f0;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/calendar/f0$d;

.field public static final enum ASUKA_PERIOD:Lnet/time4j/calendar/f0$d;

.field public static final enum AZUCHI_MOMOYAMA_PERIOD:Lnet/time4j/calendar/f0$d;

.field public static final enum EDO_PERIOD:Lnet/time4j/calendar/f0$d;

.field public static final enum HEIAN_PERIOD:Lnet/time4j/calendar/f0$d;

.field public static final enum KAMAKURA_PERIOD:Lnet/time4j/calendar/f0$d;

.field public static final enum MODERN:Lnet/time4j/calendar/f0$d;

.field public static final enum MUROMACHI_PERIOD:Lnet/time4j/calendar/f0$d;

.field public static final enum NARA_PERIOD:Lnet/time4j/calendar/f0$d;

.field public static final enum NORTHERN_COURT:Lnet/time4j/calendar/f0$d;

.field public static final enum OFFICIAL:Lnet/time4j/calendar/f0$d;

.field public static final enum SOUTHERN_COURT:Lnet/time4j/calendar/f0$d;


# direct methods
.method static constructor <clinit>()V
    .locals 23

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/calendar/f0$d$c;

    .line 3
    const-string v1, "OFFICIAL"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lnet/time4j/calendar/f0$d$c;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lnet/time4j/calendar/f0$d;->OFFICIAL:Lnet/time4j/calendar/f0$d;

    .line 11
    new-instance v1, Lnet/time4j/calendar/f0$d$d;

    .line 13
    const-string v3, "MODERN"

    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v1, v3, v4}, Lnet/time4j/calendar/f0$d$d;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lnet/time4j/calendar/f0$d;->MODERN:Lnet/time4j/calendar/f0$d;

    .line 21
    new-instance v3, Lnet/time4j/calendar/f0$d$e;

    .line 23
    const-string v5, "EDO_PERIOD"

    .line 25
    const/4 v6, 0x2

    .line 26
    invoke-direct {v3, v5, v6}, Lnet/time4j/calendar/f0$d$e;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v3, Lnet/time4j/calendar/f0$d;->EDO_PERIOD:Lnet/time4j/calendar/f0$d;

    .line 31
    new-instance v5, Lnet/time4j/calendar/f0$d$f;

    .line 33
    const-string v7, "AZUCHI_MOMOYAMA_PERIOD"

    .line 35
    const/4 v8, 0x3

    .line 36
    invoke-direct {v5, v7, v8}, Lnet/time4j/calendar/f0$d$f;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v5, Lnet/time4j/calendar/f0$d;->AZUCHI_MOMOYAMA_PERIOD:Lnet/time4j/calendar/f0$d;

    .line 41
    new-instance v7, Lnet/time4j/calendar/f0$d$g;

    .line 43
    const-string v9, "MUROMACHI_PERIOD"

    .line 45
    const/4 v10, 0x4

    .line 46
    invoke-direct {v7, v9, v10}, Lnet/time4j/calendar/f0$d$g;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v7, Lnet/time4j/calendar/f0$d;->MUROMACHI_PERIOD:Lnet/time4j/calendar/f0$d;

    .line 51
    new-instance v9, Lnet/time4j/calendar/f0$d$h;

    .line 53
    const-string v11, "NORTHERN_COURT"

    .line 55
    const/4 v12, 0x5

    .line 56
    invoke-direct {v9, v11, v12}, Lnet/time4j/calendar/f0$d$h;-><init>(Ljava/lang/String;I)V

    .line 59
    sput-object v9, Lnet/time4j/calendar/f0$d;->NORTHERN_COURT:Lnet/time4j/calendar/f0$d;

    .line 61
    new-instance v11, Lnet/time4j/calendar/f0$d$i;

    .line 63
    const-string v13, "SOUTHERN_COURT"

    .line 65
    const/4 v14, 0x6

    .line 66
    invoke-direct {v11, v13, v14}, Lnet/time4j/calendar/f0$d$i;-><init>(Ljava/lang/String;I)V

    .line 69
    sput-object v11, Lnet/time4j/calendar/f0$d;->SOUTHERN_COURT:Lnet/time4j/calendar/f0$d;

    .line 71
    new-instance v13, Lnet/time4j/calendar/f0$d$j;

    .line 73
    const-string v15, "KAMAKURA_PERIOD"

    .line 75
    move/from16 v16, v2

    .line 77
    const/4 v2, 0x7

    .line 78
    invoke-direct {v13, v15, v2}, Lnet/time4j/calendar/f0$d$j;-><init>(Ljava/lang/String;I)V

    .line 81
    sput-object v13, Lnet/time4j/calendar/f0$d;->KAMAKURA_PERIOD:Lnet/time4j/calendar/f0$d;

    .line 83
    new-instance v15, Lnet/time4j/calendar/f0$d$k;

    .line 85
    move/from16 v17, v2

    .line 87
    const-string v2, "HEIAN_PERIOD"

    .line 89
    move/from16 v18, v4

    .line 91
    const/16 v4, 0x8

    .line 93
    invoke-direct {v15, v2, v4}, Lnet/time4j/calendar/f0$d$k;-><init>(Ljava/lang/String;I)V

    .line 96
    sput-object v15, Lnet/time4j/calendar/f0$d;->HEIAN_PERIOD:Lnet/time4j/calendar/f0$d;

    .line 98
    new-instance v2, Lnet/time4j/calendar/f0$d$a;

    .line 100
    move/from16 v19, v4

    .line 102
    const-string v4, "NARA_PERIOD"

    .line 104
    move/from16 v20, v6

    .line 106
    const/16 v6, 0x9

    .line 108
    invoke-direct {v2, v4, v6}, Lnet/time4j/calendar/f0$d$a;-><init>(Ljava/lang/String;I)V

    .line 111
    sput-object v2, Lnet/time4j/calendar/f0$d;->NARA_PERIOD:Lnet/time4j/calendar/f0$d;

    .line 113
    new-instance v4, Lnet/time4j/calendar/f0$d$b;

    .line 115
    move/from16 v21, v6

    .line 117
    const-string v6, "ASUKA_PERIOD"

    .line 119
    move/from16 v22, v8

    .line 121
    const/16 v8, 0xa

    .line 123
    invoke-direct {v4, v6, v8}, Lnet/time4j/calendar/f0$d$b;-><init>(Ljava/lang/String;I)V

    .line 126
    sput-object v4, Lnet/time4j/calendar/f0$d;->ASUKA_PERIOD:Lnet/time4j/calendar/f0$d;

    .line 128
    const/16 v6, 0xb

    .line 130
    new-array v6, v6, [Lnet/time4j/calendar/f0$d;

    .line 132
    aput-object v0, v6, v16

    .line 134
    aput-object v1, v6, v18

    .line 136
    aput-object v3, v6, v20

    .line 138
    aput-object v5, v6, v22

    .line 140
    aput-object v7, v6, v10

    .line 142
    aput-object v9, v6, v12

    .line 144
    aput-object v11, v6, v14

    .line 146
    aput-object v13, v6, v17

    .line 148
    aput-object v15, v6, v19

    .line 150
    aput-object v2, v6, v21

    .line 152
    aput-object v4, v6, v8

    .line 154
    sput-object v6, Lnet/time4j/calendar/f0$d;->$VALUES:[Lnet/time4j/calendar/f0$d;

    .line 156
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method constructor <init>(Ljava/lang/String;ILnet/time4j/calendar/f0$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/calendar/f0$d;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/calendar/f0$d;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/calendar/f0$d;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/calendar/f0$d;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0$d;->$VALUES:[Lnet/time4j/calendar/f0$d;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/calendar/f0$d;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/calendar/f0$d;

    .line 9
    return-object v0
.end method
