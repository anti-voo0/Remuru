.class public Lp9/g;
.super Lp9/a;
.source "CameraFlashOpenEvent.java"


# static fields
.field public static final MSG_FAIL:Ljava/lang/String;

.field public static final MSG_OK:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "open"

    sput-object v0, Lp9/g;->MSG_OK:Ljava/lang/String;

    const-string v0, "flashfail"

    sput-object v0, Lp9/g;->MSG_FAIL:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lp9/a;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public name()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "cameraflash_open"

    .line 3
    return-object v0
.end method
