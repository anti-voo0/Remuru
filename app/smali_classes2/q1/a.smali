.class public Lq1/a;
.super Ljava/lang/Object;
.source "AutofillIdCompat.java"


# instance fields
.field private final a:Ljava/lang/Object;


# direct methods
.method private constructor <init>(Landroid/view/autofill/AutofillId;)V
    .locals 0
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lq1/a;->a:Ljava/lang/Object;

    .line 6
    return-void
.end method

.method public static b(Landroid/view/autofill/AutofillId;)Lq1/a;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lq1/a;

    .line 3
    invoke-direct {v0, p0}, Lq1/a;-><init>(Landroid/view/autofill/AutofillId;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public a()Landroid/view/autofill/AutofillId;
    .locals 1
    .annotation build Landroidx/annotation/x0;
        value = 0x1a
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lq1/a;->a:Ljava/lang/Object;

    .line 3
    check-cast v0, Landroid/view/autofill/AutofillId;

    .line 5
    return-object v0
.end method
