.class public final synthetic Landroidx/constraintlayout/motion/widget/x;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/constraintlayout/motion/widget/y;

.field public final synthetic b:[Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Landroidx/constraintlayout/motion/widget/y;[Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/x;->a:Landroidx/constraintlayout/motion/widget/y;

    .line 6
    iput-object p2, p0, Landroidx/constraintlayout/motion/widget/x;->b:[Landroid/view/View;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/x;->a:Landroidx/constraintlayout/motion/widget/y;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/x;->b:[Landroid/view/View;

    .line 5
    invoke-static {v0, v1}, Landroidx/constraintlayout/motion/widget/y;->a(Landroidx/constraintlayout/motion/widget/y;[Landroid/view/View;)V

    .line 8
    return-void
.end method
