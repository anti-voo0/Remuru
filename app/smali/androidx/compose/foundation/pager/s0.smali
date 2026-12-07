.class public final synthetic Landroidx/compose/foundation/pager/s0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/layout/g1;

.field public final synthetic b:J

.field public final synthetic c:Landroidx/compose/foundation/pager/q0;

.field public final synthetic d:J

.field public final synthetic e:Landroidx/compose/foundation/gestures/u3;

.field public final synthetic f:Landroidx/compose/ui/e$b;

.field public final synthetic g:Landroidx/compose/ui/e$c;

.field public final synthetic h:Z

.field public final synthetic i:I

.field public final synthetic j:Landroidx/collection/a2;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/g1;JLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;ZILandroidx/collection/a2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/pager/s0;->a:Landroidx/compose/foundation/lazy/layout/g1;

    .line 6
    iput-wide p2, p0, Landroidx/compose/foundation/pager/s0;->b:J

    .line 8
    iput-object p4, p0, Landroidx/compose/foundation/pager/s0;->c:Landroidx/compose/foundation/pager/q0;

    .line 10
    iput-wide p5, p0, Landroidx/compose/foundation/pager/s0;->d:J

    .line 12
    iput-object p7, p0, Landroidx/compose/foundation/pager/s0;->e:Landroidx/compose/foundation/gestures/u3;

    .line 14
    iput-object p8, p0, Landroidx/compose/foundation/pager/s0;->f:Landroidx/compose/ui/e$b;

    .line 16
    iput-object p9, p0, Landroidx/compose/foundation/pager/s0;->g:Landroidx/compose/ui/e$c;

    .line 18
    iput-boolean p10, p0, Landroidx/compose/foundation/pager/s0;->h:Z

    .line 20
    iput p11, p0, Landroidx/compose/foundation/pager/s0;->i:I

    .line 22
    iput-object p12, p0, Landroidx/compose/foundation/pager/s0;->j:Landroidx/collection/a2;

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/s0;->a:Landroidx/compose/foundation/lazy/layout/g1;

    .line 3
    iget-wide v1, p0, Landroidx/compose/foundation/pager/s0;->b:J

    .line 5
    iget-object v3, p0, Landroidx/compose/foundation/pager/s0;->c:Landroidx/compose/foundation/pager/q0;

    .line 7
    iget-wide v4, p0, Landroidx/compose/foundation/pager/s0;->d:J

    .line 9
    iget-object v6, p0, Landroidx/compose/foundation/pager/s0;->e:Landroidx/compose/foundation/gestures/u3;

    .line 11
    iget-object v7, p0, Landroidx/compose/foundation/pager/s0;->f:Landroidx/compose/ui/e$b;

    .line 13
    iget-object v8, p0, Landroidx/compose/foundation/pager/s0;->g:Landroidx/compose/ui/e$c;

    .line 15
    iget-boolean v9, p0, Landroidx/compose/foundation/pager/s0;->h:Z

    .line 17
    iget v10, p0, Landroidx/compose/foundation/pager/s0;->i:I

    .line 19
    iget-object v11, p0, Landroidx/compose/foundation/pager/s0;->j:Landroidx/collection/a2;

    .line 21
    check-cast p1, Ljava/lang/Integer;

    .line 23
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 26
    move-result v12

    .line 27
    invoke-static/range {v0 .. v12}, Landroidx/compose/foundation/pager/w0;->b(Landroidx/compose/foundation/lazy/layout/g1;JLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;ZILandroidx/collection/a2;I)Landroidx/compose/foundation/pager/n;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method
