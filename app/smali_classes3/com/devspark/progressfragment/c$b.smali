.class Lcom/devspark/progressfragment/c$b;
.super Ljava/lang/Object;
.source "SherlockGridFragment.java"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/devspark/progressfragment/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/devspark/progressfragment/c;


# direct methods
.method constructor <init>(Lcom/devspark/progressfragment/c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/devspark/progressfragment/c$b;->a:Lcom/devspark/progressfragment/c;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Lcom/devspark/progressfragment/c$b;->a:Lcom/devspark/progressfragment/c;

    .line 3
    check-cast p1, Landroid/widget/GridView;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    return-void
.end method
