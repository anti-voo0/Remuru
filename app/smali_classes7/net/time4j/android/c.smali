.class public final Lnet/time4j/android/c;
.super Ljava/lang/Object;
.source "BuildConfig.java"


# static fields
.field public static final a:Z = false

.field public static final b:Ljava/lang/String;

.field public static final c:Ljava/lang/String;

.field public static final d:I = 0x1

.field public static final e:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "net.time4j.android"

    sput-object v0, Lnet/time4j/android/c;->b:Ljava/lang/String;

    const-string v0, "release"

    sput-object v0, Lnet/time4j/android/c;->c:Ljava/lang/String;

    const-string v0, "1.0"

    sput-object v0, Lnet/time4j/android/c;->e:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method
