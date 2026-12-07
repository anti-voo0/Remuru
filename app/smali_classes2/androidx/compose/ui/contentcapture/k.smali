.class public final synthetic Landroidx/compose/ui/contentcapture/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/contentcapture/b;

.field public final synthetic b:Landroid/util/LongSparseArray;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/contentcapture/k;->a:Landroidx/compose/ui/contentcapture/b;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/contentcapture/k;->b:Landroid/util/LongSparseArray;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/contentcapture/k;->a:Landroidx/compose/ui/contentcapture/b;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/contentcapture/k;->b:Landroid/util/LongSparseArray;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/contentcapture/b$c;->a(Landroidx/compose/ui/contentcapture/b;Landroid/util/LongSparseArray;)V

    .line 8
    return-void
.end method
