.class public final synthetic Landroidx/compose/runtime/saveable/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/saveable/m;

.field public final synthetic b:Landroidx/compose/runtime/saveable/d0;

.field public final synthetic c:Landroidx/compose/runtime/saveable/w;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:[Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/saveable/m;Landroidx/compose/runtime/saveable/d0;Landroidx/compose/runtime/saveable/w;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/saveable/i;->a:Landroidx/compose/runtime/saveable/m;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/saveable/i;->b:Landroidx/compose/runtime/saveable/d0;

    .line 8
    iput-object p3, p0, Landroidx/compose/runtime/saveable/i;->c:Landroidx/compose/runtime/saveable/w;

    .line 10
    iput-object p4, p0, Landroidx/compose/runtime/saveable/i;->d:Ljava/lang/String;

    .line 12
    iput-object p5, p0, Landroidx/compose/runtime/saveable/i;->e:Ljava/lang/Object;

    .line 14
    iput-object p6, p0, Landroidx/compose/runtime/saveable/i;->f:[Ljava/lang/Object;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/saveable/i;->a:Landroidx/compose/runtime/saveable/m;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/saveable/i;->b:Landroidx/compose/runtime/saveable/d0;

    .line 5
    iget-object v2, p0, Landroidx/compose/runtime/saveable/i;->c:Landroidx/compose/runtime/saveable/w;

    .line 7
    iget-object v3, p0, Landroidx/compose/runtime/saveable/i;->d:Ljava/lang/String;

    .line 9
    iget-object v4, p0, Landroidx/compose/runtime/saveable/i;->e:Ljava/lang/Object;

    .line 11
    iget-object v5, p0, Landroidx/compose/runtime/saveable/i;->f:[Ljava/lang/Object;

    .line 13
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/runtime/saveable/m;->e(Landroidx/compose/runtime/saveable/d0;Landroidx/compose/runtime/saveable/w;Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/Object;)V

    .line 16
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object v0
.end method
