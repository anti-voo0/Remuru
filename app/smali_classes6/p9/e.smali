.class public Lp9/e;
.super Lp9/a;
.source "CameraDestroyEvent.java"


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lp9/a;-><init>()V

    .line 4
    const-string v0, "close"

    .line 6
    iput-object v0, p0, Lcom/sand/common/Jsonable;->msg:Ljava/lang/String;

    .line 8
    return-void
.end method


# virtual methods
.method public name()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "camera_destroy"

    .line 3
    return-object v0
.end method
