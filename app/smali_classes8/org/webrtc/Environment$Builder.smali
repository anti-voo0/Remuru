.class public Lorg/webrtc/Environment$Builder;
.super Ljava/lang/Object;
.source "Environment.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/Environment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field private fieldTrials:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public build()Lorg/webrtc/Environment;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lorg/webrtc/Environment;

    .line 3
    iget-object v1, p0, Lorg/webrtc/Environment$Builder;->fieldTrials:Ljava/lang/String;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lorg/webrtc/Environment;-><init>(Ljava/lang/String;Lorg/webrtc/q0;)V

    .line 9
    return-object v0
.end method

.method public setFieldTrials(Ljava/lang/String;)Lorg/webrtc/Environment$Builder;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lorg/webrtc/Environment$Builder;->fieldTrials:Ljava/lang/String;

    .line 3
    return-object p0
.end method
