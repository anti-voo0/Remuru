.class public final synthetic Landroidx/compose/material3/ql;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/kk;

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Landroidx/compose/material3/nl;

.field public final synthetic d:J

.field public final synthetic e:Landroidx/compose/ui/unit/x;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/kk;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/nl;JLandroidx/compose/ui/unit/x;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/ql;->a:Landroidx/compose/material3/kk;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/ql;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/ql;->c:Landroidx/compose/material3/nl;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material3/ql;->d:J

    .line 12
    iput-object p6, p0, Landroidx/compose/material3/ql;->e:Landroidx/compose/ui/unit/x;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ql;->a:Landroidx/compose/material3/kk;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/ql;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/ql;->c:Landroidx/compose/material3/nl;

    .line 7
    iget-wide v3, p0, Landroidx/compose/material3/ql;->d:J

    .line 9
    iget-object v5, p0, Landroidx/compose/material3/ql;->e:Landroidx/compose/ui/unit/x;

    .line 11
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/material3/kk;->u(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/nl;JLandroidx/compose/ui/unit/x;)V

    .line 14
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object v0
.end method
