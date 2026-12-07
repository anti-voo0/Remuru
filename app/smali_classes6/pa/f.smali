.class public final synthetic Lpa/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:Lqa/a;


# direct methods
.method public synthetic constructor <init>(Lqa/a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lpa/f;->a:Lqa/a;

    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lpa/f;->a:Lqa/a;

    .line 3
    invoke-static {v0, p1, p2}, Lpa/g;->a(Lqa/a;Landroid/content/DialogInterface;I)V

    .line 6
    return-void
.end method
