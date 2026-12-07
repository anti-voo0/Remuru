.class public final enum Lcom/google/android/gms/internal/measurement/zzlm;
.super Ljava/lang/Enum;
.source "com.google.android.gms:play-services-measurement-base@@22.1.0"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/google/android/gms/internal/measurement/zzlm;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum zza:Lcom/google/android/gms/internal/measurement/zzlm;

.field public static final enum zzb:Lcom/google/android/gms/internal/measurement/zzlm;

.field public static final enum zzc:Lcom/google/android/gms/internal/measurement/zzlm;

.field public static final enum zzd:Lcom/google/android/gms/internal/measurement/zzlm;

.field public static final enum zze:Lcom/google/android/gms/internal/measurement/zzlm;

.field public static final enum zzf:Lcom/google/android/gms/internal/measurement/zzlm;

.field public static final enum zzg:Lcom/google/android/gms/internal/measurement/zzlm;

.field public static final enum zzh:Lcom/google/android/gms/internal/measurement/zzlm;

.field public static final enum zzi:Lcom/google/android/gms/internal/measurement/zzlm;

.field public static final enum zzj:Lcom/google/android/gms/internal/measurement/zzlm;

.field private static final synthetic zzk:[Lcom/google/android/gms/internal/measurement/zzlm;


# instance fields
.field private final zzl:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 21

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/zzlm;

    .line 3
    const-class v4, Ljava/lang/Void;

    .line 5
    const/4 v5, 0x0

    .line 6
    const-string v1, "VOID"

    .line 8
    const/4 v2, 0x0

    .line 9
    const-class v3, Ljava/lang/Void;

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/google/android/gms/internal/measurement/zzlm;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 14
    sput-object v0, Lcom/google/android/gms/internal/measurement/zzlm;->zza:Lcom/google/android/gms/internal/measurement/zzlm;

    .line 16
    new-instance v1, Lcom/google/android/gms/internal/measurement/zzlm;

    .line 18
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    move-result-object v6

    .line 22
    const-string v2, "INT"

    .line 24
    const/4 v3, 0x1

    .line 25
    sget-object v4, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 27
    const-class v5, Ljava/lang/Integer;

    .line 29
    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/measurement/zzlm;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 32
    sput-object v1, Lcom/google/android/gms/internal/measurement/zzlm;->zzb:Lcom/google/android/gms/internal/measurement/zzlm;

    .line 34
    new-instance v2, Lcom/google/android/gms/internal/measurement/zzlm;

    .line 36
    const-wide/16 v5, 0x0

    .line 38
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    move-result-object v10

    .line 42
    const-string v6, "LONG"

    .line 44
    const/4 v7, 0x2

    .line 45
    sget-object v8, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 47
    const-class v9, Ljava/lang/Long;

    .line 49
    move-object v5, v2

    .line 50
    invoke-direct/range {v5 .. v10}, Lcom/google/android/gms/internal/measurement/zzlm;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 53
    sput-object v2, Lcom/google/android/gms/internal/measurement/zzlm;->zzc:Lcom/google/android/gms/internal/measurement/zzlm;

    .line 55
    new-instance v3, Lcom/google/android/gms/internal/measurement/zzlm;

    .line 57
    const/4 v5, 0x0

    .line 58
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 61
    move-result-object v10

    .line 62
    const-string v6, "FLOAT"

    .line 64
    const/4 v7, 0x3

    .line 65
    sget-object v8, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 67
    const-class v9, Ljava/lang/Float;

    .line 69
    move-object v5, v3

    .line 70
    invoke-direct/range {v5 .. v10}, Lcom/google/android/gms/internal/measurement/zzlm;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 73
    sput-object v3, Lcom/google/android/gms/internal/measurement/zzlm;->zzd:Lcom/google/android/gms/internal/measurement/zzlm;

    .line 75
    new-instance v5, Lcom/google/android/gms/internal/measurement/zzlm;

    .line 77
    const-wide/16 v6, 0x0

    .line 79
    invoke-static {v6, v7}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 82
    move-result-object v10

    .line 83
    const-string v6, "DOUBLE"

    .line 85
    const/4 v7, 0x4

    .line 86
    sget-object v8, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 88
    const-class v9, Ljava/lang/Double;

    .line 90
    invoke-direct/range {v5 .. v10}, Lcom/google/android/gms/internal/measurement/zzlm;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 93
    sput-object v5, Lcom/google/android/gms/internal/measurement/zzlm;->zze:Lcom/google/android/gms/internal/measurement/zzlm;

    .line 95
    new-instance v6, Lcom/google/android/gms/internal/measurement/zzlm;

    .line 97
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 99
    const-string v7, "BOOLEAN"

    .line 101
    const/4 v8, 0x5

    .line 102
    sget-object v9, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 104
    const-class v10, Ljava/lang/Boolean;

    .line 106
    invoke-direct/range {v6 .. v11}, Lcom/google/android/gms/internal/measurement/zzlm;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 109
    sput-object v6, Lcom/google/android/gms/internal/measurement/zzlm;->zzf:Lcom/google/android/gms/internal/measurement/zzlm;

    .line 111
    new-instance v7, Lcom/google/android/gms/internal/measurement/zzlm;

    .line 113
    const-class v11, Ljava/lang/String;

    .line 115
    const-string v12, ""

    .line 117
    const-string v8, "STRING"

    .line 119
    const/4 v9, 0x6

    .line 120
    const-class v10, Ljava/lang/String;

    .line 122
    invoke-direct/range {v7 .. v12}, Lcom/google/android/gms/internal/measurement/zzlm;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 125
    move-object v13, v7

    .line 126
    sput-object v13, Lcom/google/android/gms/internal/measurement/zzlm;->zzg:Lcom/google/android/gms/internal/measurement/zzlm;

    .line 128
    new-instance v7, Lcom/google/android/gms/internal/measurement/zzlm;

    .line 130
    const-class v11, Lcom/google/android/gms/internal/measurement/zzjs;

    .line 132
    sget-object v12, Lcom/google/android/gms/internal/measurement/zzjs;->zza:Lcom/google/android/gms/internal/measurement/zzjs;

    .line 134
    const-string v8, "BYTE_STRING"

    .line 136
    const/4 v9, 0x7

    .line 137
    const-class v10, Lcom/google/android/gms/internal/measurement/zzjs;

    .line 139
    invoke-direct/range {v7 .. v12}, Lcom/google/android/gms/internal/measurement/zzlm;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 142
    move-object v14, v7

    .line 143
    sput-object v14, Lcom/google/android/gms/internal/measurement/zzlm;->zzh:Lcom/google/android/gms/internal/measurement/zzlm;

    .line 145
    new-instance v7, Lcom/google/android/gms/internal/measurement/zzlm;

    .line 147
    const-class v11, Ljava/lang/Integer;

    .line 149
    const/4 v12, 0x0

    .line 150
    const-string v8, "ENUM"

    .line 152
    const/16 v9, 0x8

    .line 154
    move-object v10, v4

    .line 155
    invoke-direct/range {v7 .. v12}, Lcom/google/android/gms/internal/measurement/zzlm;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 158
    sput-object v7, Lcom/google/android/gms/internal/measurement/zzlm;->zzi:Lcom/google/android/gms/internal/measurement/zzlm;

    .line 160
    new-instance v9, Lcom/google/android/gms/internal/measurement/zzlm;

    .line 162
    const-class v19, Ljava/lang/Object;

    .line 164
    const/16 v20, 0x0

    .line 166
    const-string v16, "MESSAGE"

    .line 168
    const/16 v17, 0x9

    .line 170
    const-class v18, Ljava/lang/Object;

    .line 172
    move-object v15, v9

    .line 173
    invoke-direct/range {v15 .. v20}, Lcom/google/android/gms/internal/measurement/zzlm;-><init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;)V

    .line 176
    sput-object v9, Lcom/google/android/gms/internal/measurement/zzlm;->zzj:Lcom/google/android/gms/internal/measurement/zzlm;

    .line 178
    move-object v4, v5

    .line 179
    move-object v5, v6

    .line 180
    move-object v8, v7

    .line 181
    move-object v6, v13

    .line 182
    move-object v7, v14

    .line 183
    filled-new-array/range {v0 .. v9}, [Lcom/google/android/gms/internal/measurement/zzlm;

    .line 186
    move-result-object v0

    .line 187
    sput-object v0, Lcom/google/android/gms/internal/measurement/zzlm;->zzk:[Lcom/google/android/gms/internal/measurement/zzlm;

    .line 189
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/Class;Ljava/lang/Class;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    iput-object p4, p0, Lcom/google/android/gms/internal/measurement/zzlm;->zzl:Ljava/lang/Class;

    .line 6
    return-void
.end method

.method public static values()[Lcom/google/android/gms/internal/measurement/zzlm;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/zzlm;->zzk:[Lcom/google/android/gms/internal/measurement/zzlm;

    .line 3
    invoke-virtual {v0}, [Lcom/google/android/gms/internal/measurement/zzlm;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/google/android/gms/internal/measurement/zzlm;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final zza()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/zzlm;->zzl:Ljava/lang/Class;

    .line 3
    return-object v0
.end method
