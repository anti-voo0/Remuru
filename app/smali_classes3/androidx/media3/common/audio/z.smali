.class public final synthetic Landroidx/media3/common/audio/z;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/t;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Landroidx/media3/common/audio/x$c;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(JLandroidx/media3/common/audio/x$c;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/media3/common/audio/z;->a:J

    .line 6
    iput-object p3, p0, Landroidx/media3/common/audio/z;->b:Landroidx/media3/common/audio/x$c;

    .line 8
    iput-wide p4, p0, Landroidx/media3/common/audio/z;->c:J

    .line 10
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/audio/z;->a:J

    .line 3
    iget-object v2, p0, Landroidx/media3/common/audio/z;->b:Landroidx/media3/common/audio/x$c;

    .line 5
    iget-wide v3, p0, Landroidx/media3/common/audio/z;->c:J

    .line 7
    move-object v5, p1

    .line 8
    check-cast v5, Landroid/util/Pair;

    .line 10
    invoke-static/range {v0 .. v5}, Landroidx/media3/common/audio/x$b;->a(JLandroidx/media3/common/audio/x$c;JLandroid/util/Pair;)Ljava/lang/Float;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
