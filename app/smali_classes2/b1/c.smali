.class public final synthetic Lb1/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroid/text/Spannable;

.field public final synthetic b:Lkotlin/jvm/functions/Function4;


# direct methods
.method public synthetic constructor <init>(Landroid/text/Spannable;Lkotlin/jvm/functions/Function4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lb1/c;->a:Landroid/text/Spannable;

    .line 6
    iput-object p2, p0, Lb1/c;->b:Lkotlin/jvm/functions/Function4;

    .line 8
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lb1/c;->a:Landroid/text/Spannable;

    .line 3
    iget-object v1, p0, Lb1/c;->b:Lkotlin/jvm/functions/Function4;

    .line 5
    check-cast p1, Landroidx/compose/ui/text/z3;

    .line 7
    check-cast p2, Ljava/lang/Integer;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 12
    move-result p2

    .line 13
    check-cast p3, Ljava/lang/Integer;

    .line 15
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 18
    move-result p3

    .line 19
    invoke-static {v0, v1, p1, p2, p3}, Lb1/d;->a(Landroid/text/Spannable;Lkotlin/jvm/functions/Function4;Landroidx/compose/ui/text/z3;II)Lkotlin/Unit;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
