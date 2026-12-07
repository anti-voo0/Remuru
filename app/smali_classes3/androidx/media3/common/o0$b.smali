.class final Landroidx/media3/common/o0$b;
.super Ljava/lang/Object;
.source "ForwardingSimpleBasePlayer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field public final a:Landroidx/media3/common/g4$b;

.field public final b:Landroidx/media3/common/g4$b;

.field public final c:Landroidx/media3/common/g4$b;

.field public final d:Landroidx/media3/common/g4$b;

.field public final e:Landroidx/media3/common/g4$b;


# direct methods
.method public constructor <init>(Landroidx/media3/common/m1;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/media3/common/g4$b;

    .line 6
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    new-instance v1, Landroidx/media3/common/p0;

    .line 11
    invoke-direct {v1, p1}, Landroidx/media3/common/p0;-><init>(Landroidx/media3/common/m1;)V

    .line 14
    invoke-direct {v0, v1}, Landroidx/media3/common/g4$b;-><init>(Landroidx/media3/common/g4$g;)V

    .line 17
    iput-object v0, p0, Landroidx/media3/common/o0$b;->a:Landroidx/media3/common/g4$b;

    .line 19
    new-instance v0, Landroidx/media3/common/g4$b;

    .line 21
    new-instance v1, Landroidx/media3/common/q0;

    .line 23
    invoke-direct {v1, p1}, Landroidx/media3/common/q0;-><init>(Landroidx/media3/common/m1;)V

    .line 26
    invoke-direct {v0, v1}, Landroidx/media3/common/g4$b;-><init>(Landroidx/media3/common/g4$g;)V

    .line 29
    iput-object v0, p0, Landroidx/media3/common/o0$b;->b:Landroidx/media3/common/g4$b;

    .line 31
    new-instance v0, Landroidx/media3/common/g4$b;

    .line 33
    new-instance v1, Landroidx/media3/common/r0;

    .line 35
    invoke-direct {v1, p1}, Landroidx/media3/common/r0;-><init>(Landroidx/media3/common/m1;)V

    .line 38
    invoke-direct {v0, v1}, Landroidx/media3/common/g4$b;-><init>(Landroidx/media3/common/g4$g;)V

    .line 41
    iput-object v0, p0, Landroidx/media3/common/o0$b;->c:Landroidx/media3/common/g4$b;

    .line 43
    new-instance v0, Landroidx/media3/common/g4$b;

    .line 45
    new-instance v1, Landroidx/media3/common/s0;

    .line 47
    invoke-direct {v1, p1}, Landroidx/media3/common/s0;-><init>(Landroidx/media3/common/m1;)V

    .line 50
    invoke-direct {v0, v1}, Landroidx/media3/common/g4$b;-><init>(Landroidx/media3/common/g4$g;)V

    .line 53
    iput-object v0, p0, Landroidx/media3/common/o0$b;->d:Landroidx/media3/common/g4$b;

    .line 55
    new-instance v0, Landroidx/media3/common/g4$b;

    .line 57
    new-instance v1, Landroidx/media3/common/t0;

    .line 59
    invoke-direct {v1, p1}, Landroidx/media3/common/t0;-><init>(Landroidx/media3/common/m1;)V

    .line 62
    invoke-direct {v0, v1}, Landroidx/media3/common/g4$b;-><init>(Landroidx/media3/common/g4$g;)V

    .line 65
    iput-object v0, p0, Landroidx/media3/common/o0$b;->e:Landroidx/media3/common/g4$b;

    .line 67
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0$b;->a:Landroidx/media3/common/g4$b;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/media3/common/g4$b;->e(J)V

    .line 6
    iget-object v0, p0, Landroidx/media3/common/o0$b;->b:Landroidx/media3/common/g4$b;

    .line 8
    invoke-virtual {v0, p1, p2}, Landroidx/media3/common/g4$b;->e(J)V

    .line 11
    iget-object p1, p0, Landroidx/media3/common/o0$b;->c:Landroidx/media3/common/g4$b;

    .line 13
    invoke-virtual {p1, p3, p4}, Landroidx/media3/common/g4$b;->e(J)V

    .line 16
    iget-object p1, p0, Landroidx/media3/common/o0$b;->d:Landroidx/media3/common/g4$b;

    .line 18
    invoke-virtual {p1, p3, p4}, Landroidx/media3/common/g4$b;->e(J)V

    .line 21
    iget-object p1, p0, Landroidx/media3/common/o0$b;->e:Landroidx/media3/common/g4$b;

    .line 23
    const-wide/16 p2, 0x0

    .line 25
    invoke-virtual {p1, p2, p3}, Landroidx/media3/common/g4$b;->e(J)V

    .line 28
    return-void
.end method
