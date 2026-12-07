.class public interface abstract Landroidx/media3/exoplayer/audio/o1$f;
.super Ljava/lang/Object;
.source "DefaultAudioSink.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/o1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "f"
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final a:Landroidx/media3/exoplayer/audio/o1$f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/q1;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/exoplayer/audio/o1$f;->a:Landroidx/media3/exoplayer/audio/o1$f;

    .line 8
    return-void
.end method


# virtual methods
.method public a(I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/common/util/r1;->d0(I)I

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public abstract b(Landroidx/media3/exoplayer/audio/AudioSink$a;Landroidx/media3/common/h;ILandroid/content/Context;)Landroid/media/AudioTrack;
    .param p4    # Landroid/content/Context;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
.end method
