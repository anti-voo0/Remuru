.class public final synthetic Landroidx/compose/runtime/composer/linkbuffer/x;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/compose/runtime/composer/linkbuffer/w$a;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/composer/linkbuffer/w;

.field public final synthetic b:Le0/e;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/x;->a:Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/composer/linkbuffer/x;->b:Le0/e;

    .line 8
    return-void
.end method


# virtual methods
.method public final a(IILjava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/x;->a:Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/x;->b:Le0/e;

    .line 5
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/compose/runtime/composer/linkbuffer/z;->a(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;IILjava/lang/Object;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method
