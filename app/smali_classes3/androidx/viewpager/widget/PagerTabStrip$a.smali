.class Landroidx/viewpager/widget/PagerTabStrip$a;
.super Ljava/lang/Object;
.source "PagerTabStrip.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/viewpager/widget/PagerTabStrip;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/viewpager/widget/PagerTabStrip;


# direct methods
.method constructor <init>(Landroidx/viewpager/widget/PagerTabStrip;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/viewpager/widget/PagerTabStrip$a;->a:Landroidx/viewpager/widget/PagerTabStrip;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/viewpager/widget/PagerTabStrip$a;->a:Landroidx/viewpager/widget/PagerTabStrip;

    .line 3
    iget-object p1, p1, Landroidx/viewpager/widget/PagerTitleStrip;->a:Landroidx/viewpager/widget/ViewPager;

    .line 5
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->x()I

    .line 8
    move-result v0

    .line 9
    add-int/lit8 v0, v0, -0x1

    .line 11
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->Y(I)V

    .line 14
    return-void
.end method
