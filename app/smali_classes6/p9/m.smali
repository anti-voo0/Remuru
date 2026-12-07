.class public Lp9/m;
.super Lp9/a;
.source "InitVirtualDisplayEvent.java"


# instance fields
.field public result:I

.field public time:J


# direct methods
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
    const-string v0, "init_virtualdisplay"

    .line 3
    return-object v0
.end method
