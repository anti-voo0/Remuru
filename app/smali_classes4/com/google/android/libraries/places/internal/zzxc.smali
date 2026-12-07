.class final Lcom/google/android/libraries/places/internal/zzxc;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# static fields
.field public static final synthetic zza:I

.field private static final zzb:Lcom/google/common/escape/h;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/escape/i;->a()Lcom/google/common/escape/i$b;

    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x22

    .line 7
    const-string v2, "&quot;"

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/google/common/escape/i$b;->b(CLjava/lang/String;)Lcom/google/common/escape/i$b;

    .line 12
    const/16 v1, 0x27

    .line 14
    const-string v2, "&#39;"

    .line 16
    invoke-virtual {v0, v1, v2}, Lcom/google/common/escape/i$b;->b(CLjava/lang/String;)Lcom/google/common/escape/i$b;

    .line 19
    const/16 v1, 0x26

    .line 21
    const-string v2, "&amp;"

    .line 23
    invoke-virtual {v0, v1, v2}, Lcom/google/common/escape/i$b;->b(CLjava/lang/String;)Lcom/google/common/escape/i$b;

    .line 26
    const/16 v1, 0x3c

    .line 28
    const-string v2, "&lt;"

    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/google/common/escape/i$b;->b(CLjava/lang/String;)Lcom/google/common/escape/i$b;

    .line 33
    const/16 v1, 0x3e

    .line 35
    const-string v2, "&gt;"

    .line 37
    invoke-virtual {v0, v1, v2}, Lcom/google/common/escape/i$b;->b(CLjava/lang/String;)Lcom/google/common/escape/i$b;

    .line 40
    invoke-virtual {v0}, Lcom/google/common/escape/i$b;->c()Lcom/google/common/escape/h;

    .line 43
    move-result-object v0

    .line 44
    sput-object v0, Lcom/google/android/libraries/places/internal/zzxc;->zzb:Lcom/google/common/escape/h;

    .line 46
    return-void
.end method

.method static zza(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/android/libraries/places/internal/zzxc;->zzb:Lcom/google/common/escape/h;

    .line 3
    invoke-virtual {v0, p0}, Lcom/google/common/escape/h;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
