.class public final synthetic Landroidx/compose/runtime/composer/gapbuffer/changelist/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/k;->a:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/k;->b:Ljava/lang/String;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/k;->a:Landroidx/compose/runtime/composer/gapbuffer/changelist/m;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/k;->b:Ljava/lang/String;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/m;->c(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/CharSequence;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
