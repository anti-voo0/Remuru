.class Landroidx/media3/common/o0$c;
.super Ljava/lang/Object;
.source "ForwardingSimpleBasePlayer.java"

# interfaces
.implements Landroidx/media3/common/m1$g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/common/o0;


# direct methods
.method private constructor <init>(Landroidx/media3/common/o0;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/o0$c;->a:Landroidx/media3/common/o0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/o0;Landroidx/media3/common/o0$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/common/o0$c;-><init>(Landroidx/media3/common/o0;)V

    return-void
.end method


# virtual methods
.method public M(Landroidx/media3/common/m1;Landroidx/media3/common/m1$f;)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/common/o0$c;->a:Landroidx/media3/common/o0;

    .line 3
    invoke-virtual {p1}, Landroidx/media3/common/g4;->c5()V

    .line 6
    return-void
.end method

.method public U(ZI)V
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/media3/common/o0$c;->a:Landroidx/media3/common/o0;

    .line 3
    invoke-static {p1, p2}, Landroidx/media3/common/o0;->n5(Landroidx/media3/common/o0;I)I

    .line 6
    return-void
.end method

.method public X(Landroidx/media3/common/m1$k;Landroidx/media3/common/m1$k;I)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0$c;->a:Landroidx/media3/common/o0;

    .line 3
    invoke-static {v0, p3}, Landroidx/media3/common/o0;->o5(Landroidx/media3/common/o0;I)I

    .line 6
    iget-object p3, p0, Landroidx/media3/common/o0$c;->a:Landroidx/media3/common/o0;

    .line 8
    iget-wide v0, p2, Landroidx/media3/common/m1$k;->g:J

    .line 10
    invoke-static {p3, v0, v1}, Landroidx/media3/common/o0;->p5(Landroidx/media3/common/o0;J)J

    .line 13
    iget-object p2, p0, Landroidx/media3/common/o0$c;->a:Landroidx/media3/common/o0;

    .line 15
    invoke-static {p2}, Landroidx/media3/common/o0;->q5(Landroidx/media3/common/o0;)Landroidx/media3/common/o0$b;

    .line 18
    move-result-object p2

    .line 19
    iget-wide v0, p1, Landroidx/media3/common/m1$k;->g:J

    .line 21
    iget-wide v2, p1, Landroidx/media3/common/m1$k;->h:J

    .line 23
    invoke-virtual {p2, v0, v1, v2, v3}, Landroidx/media3/common/o0$b;->a(JJ)V

    .line 26
    iget-object p1, p0, Landroidx/media3/common/o0$c;->a:Landroidx/media3/common/o0;

    .line 28
    new-instance p2, Landroidx/media3/common/o0$b;

    .line 30
    invoke-static {p1}, Landroidx/media3/common/o0;->s5(Landroidx/media3/common/o0;)Landroidx/media3/common/m1;

    .line 33
    move-result-object p3

    .line 34
    invoke-direct {p2, p3}, Landroidx/media3/common/o0$b;-><init>(Landroidx/media3/common/m1;)V

    .line 37
    invoke-static {p1, p2}, Landroidx/media3/common/o0;->r5(Landroidx/media3/common/o0;Landroidx/media3/common/o0$b;)Landroidx/media3/common/o0$b;

    .line 40
    return-void
.end method

.method public f0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0$c;->a:Landroidx/media3/common/o0;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/media3/common/o0;->t5(Landroidx/media3/common/o0;Z)Z

    .line 7
    return-void
.end method

.method public z(Landroidx/media3/common/g1;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/o0$c;->a:Landroidx/media3/common/o0;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/common/o0;->m5(Landroidx/media3/common/o0;Landroidx/media3/common/g1;)Landroidx/media3/common/g1;

    .line 6
    return-void
.end method
