.class public interface abstract Landroidx/media3/exoplayer/audio/o1$e;
.super Ljava/lang/Object;
.source "DefaultAudioSink.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/o1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "e"
.end annotation


# static fields
.field public static final a:Landroidx/media3/exoplayer/audio/o1$e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/audio/p1$a;

    .line 3
    invoke-direct {v0}, Landroidx/media3/exoplayer/audio/p1$a;-><init>()V

    .line 6
    new-instance v1, Landroidx/media3/exoplayer/audio/p1;

    .line 8
    invoke-direct {v1, v0}, Landroidx/media3/exoplayer/audio/p1;-><init>(Landroidx/media3/exoplayer/audio/p1$a;)V

    .line 11
    sput-object v1, Landroidx/media3/exoplayer/audio/o1$e;->a:Landroidx/media3/exoplayer/audio/o1$e;

    .line 13
    return-void
.end method


# virtual methods
.method public abstract a(IIIIIID)I
.end method
