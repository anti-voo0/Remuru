.class public Landroidx/appcompat/app/AlertController$f;
.super Ljava/lang/Object;
.source "AlertController.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/app/AlertController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/appcompat/app/AlertController$f$e;
    }
.end annotation


# instance fields
.field public A:I

.field public B:I

.field public C:I

.field public D:I

.field public E:Z

.field public F:[Z

.field public G:Z

.field public H:Z

.field public I:I

.field public J:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

.field public K:Landroid/database/Cursor;

.field public L:Ljava/lang/String;

.field public M:Ljava/lang/String;

.field public N:Z

.field public O:Landroid/widget/AdapterView$OnItemSelectedListener;

.field public P:Landroidx/appcompat/app/AlertController$f$e;

.field public Q:Z

.field public final a:Landroid/content/Context;

.field public final b:Landroid/view/LayoutInflater;

.field public c:I

.field public d:Landroid/graphics/drawable/Drawable;

.field public e:I

.field public f:Ljava/lang/CharSequence;

.field public g:Landroid/view/View;

.field public h:Ljava/lang/CharSequence;

.field public i:Ljava/lang/CharSequence;

.field public j:Landroid/graphics/drawable/Drawable;

.field public k:Landroid/content/DialogInterface$OnClickListener;

.field public l:Ljava/lang/CharSequence;

.field public m:Landroid/graphics/drawable/Drawable;

.field public n:Landroid/content/DialogInterface$OnClickListener;

.field public o:Ljava/lang/CharSequence;

.field public p:Landroid/graphics/drawable/Drawable;

.field public q:Landroid/content/DialogInterface$OnClickListener;

.field public r:Z

.field public s:Landroid/content/DialogInterface$OnCancelListener;

.field public t:Landroid/content/DialogInterface$OnDismissListener;

.field public u:Landroid/content/DialogInterface$OnKeyListener;

.field public v:[Ljava/lang/CharSequence;

.field public w:Landroid/widget/ListAdapter;

.field public x:Landroid/content/DialogInterface$OnClickListener;

.field public y:I

.field public z:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/appcompat/app/AlertController$f;->c:I

    .line 7
    iput v0, p0, Landroidx/appcompat/app/AlertController$f;->e:I

    .line 9
    iput-boolean v0, p0, Landroidx/appcompat/app/AlertController$f;->E:Z

    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Landroidx/appcompat/app/AlertController$f;->I:I

    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Landroidx/appcompat/app/AlertController$f;->Q:Z

    .line 17
    iput-object p1, p0, Landroidx/appcompat/app/AlertController$f;->a:Landroid/content/Context;

    .line 19
    iput-boolean v0, p0, Landroidx/appcompat/app/AlertController$f;->r:Z

    .line 21
    const-string v0, "layout_inflater"

    .line 23
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroid/view/LayoutInflater;

    .line 29
    iput-object p1, p0, Landroidx/appcompat/app/AlertController$f;->b:Landroid/view/LayoutInflater;

    .line 31
    return-void
.end method

.method private b(Landroidx/appcompat/app/AlertController;)V
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$f;->b:Landroid/view/LayoutInflater;

    .line 3
    iget v1, p1, Landroidx/appcompat/app/AlertController;->L:I

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 9
    move-result-object v0

    .line 10
    move-object v6, v0

    .line 11
    check-cast v6, Landroidx/appcompat/app/AlertController$RecycleListView;

    .line 13
    iget-boolean v0, p0, Landroidx/appcompat/app/AlertController$f;->G:Z

    .line 15
    if-eqz v0, :cond_1

    .line 17
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$f;->K:Landroid/database/Cursor;

    .line 19
    if-nez v0, :cond_0

    .line 21
    new-instance v1, Landroidx/appcompat/app/AlertController$f$a;

    .line 23
    iget-object v3, p0, Landroidx/appcompat/app/AlertController$f;->a:Landroid/content/Context;

    .line 25
    iget v4, p1, Landroidx/appcompat/app/AlertController;->M:I

    .line 27
    const v5, 0x1020014

    .line 30
    move-object v7, v6

    .line 31
    iget-object v6, p0, Landroidx/appcompat/app/AlertController$f;->v:[Ljava/lang/CharSequence;

    .line 33
    move-object v2, p0

    .line 34
    invoke-direct/range {v1 .. v7}, Landroidx/appcompat/app/AlertController$f$a;-><init>(Landroidx/appcompat/app/AlertController$f;Landroid/content/Context;II[Ljava/lang/CharSequence;Landroidx/appcompat/app/AlertController$RecycleListView;)V

    .line 37
    move-object v6, v7

    .line 38
    move-object v7, p1

    .line 39
    goto :goto_2

    .line 40
    :cond_0
    move-object v2, p0

    .line 41
    move-object v7, v6

    .line 42
    new-instance v1, Landroidx/appcompat/app/AlertController$f$b;

    .line 44
    iget-object v3, v2, Landroidx/appcompat/app/AlertController$f;->a:Landroid/content/Context;

    .line 46
    iget-object v4, v2, Landroidx/appcompat/app/AlertController$f;->K:Landroid/database/Cursor;

    .line 48
    const/4 v5, 0x0

    .line 49
    move-object v7, p1

    .line 50
    invoke-direct/range {v1 .. v7}, Landroidx/appcompat/app/AlertController$f$b;-><init>(Landroidx/appcompat/app/AlertController$f;Landroid/content/Context;Landroid/database/Cursor;ZLandroidx/appcompat/app/AlertController$RecycleListView;Landroidx/appcompat/app/AlertController;)V

    .line 53
    goto :goto_2

    .line 54
    :cond_1
    move-object v2, p0

    .line 55
    move-object v7, p1

    .line 56
    iget-boolean p1, v2, Landroidx/appcompat/app/AlertController$f;->H:Z

    .line 58
    if-eqz p1, :cond_2

    .line 60
    iget p1, v7, Landroidx/appcompat/app/AlertController;->N:I

    .line 62
    :goto_0
    move v10, p1

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    iget p1, v7, Landroidx/appcompat/app/AlertController;->O:I

    .line 66
    goto :goto_0

    .line 67
    :goto_1
    iget-object p1, v2, Landroidx/appcompat/app/AlertController$f;->K:Landroid/database/Cursor;

    .line 69
    const v0, 0x1020014

    .line 72
    if-eqz p1, :cond_3

    .line 74
    new-instance v8, Landroid/widget/SimpleCursorAdapter;

    .line 76
    iget-object v9, v2, Landroidx/appcompat/app/AlertController$f;->a:Landroid/content/Context;

    .line 78
    iget-object v11, v2, Landroidx/appcompat/app/AlertController$f;->K:Landroid/database/Cursor;

    .line 80
    iget-object p1, v2, Landroidx/appcompat/app/AlertController$f;->L:Ljava/lang/String;

    .line 82
    filled-new-array {p1}, [Ljava/lang/String;

    .line 85
    move-result-object v12

    .line 86
    filled-new-array {v0}, [I

    .line 89
    move-result-object v13

    .line 90
    invoke-direct/range {v8 .. v13}, Landroid/widget/SimpleCursorAdapter;-><init>(Landroid/content/Context;ILandroid/database/Cursor;[Ljava/lang/String;[I)V

    .line 93
    move-object v1, v8

    .line 94
    goto :goto_2

    .line 95
    :cond_3
    iget-object v1, v2, Landroidx/appcompat/app/AlertController$f;->w:Landroid/widget/ListAdapter;

    .line 97
    if-eqz v1, :cond_4

    .line 99
    goto :goto_2

    .line 100
    :cond_4
    new-instance v1, Landroidx/appcompat/app/AlertController$h;

    .line 102
    iget-object p1, v2, Landroidx/appcompat/app/AlertController$f;->a:Landroid/content/Context;

    .line 104
    iget-object v3, v2, Landroidx/appcompat/app/AlertController$f;->v:[Ljava/lang/CharSequence;

    .line 106
    invoke-direct {v1, p1, v10, v0, v3}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;II[Ljava/lang/Object;)V

    .line 109
    :goto_2
    iget-object p1, v2, Landroidx/appcompat/app/AlertController$f;->P:Landroidx/appcompat/app/AlertController$f$e;

    .line 111
    if-eqz p1, :cond_5

    .line 113
    invoke-interface {p1, v6}, Landroidx/appcompat/app/AlertController$f$e;->a(Landroid/widget/ListView;)V

    .line 116
    :cond_5
    iput-object v1, v7, Landroidx/appcompat/app/AlertController;->H:Landroid/widget/ListAdapter;

    .line 118
    iget p1, v2, Landroidx/appcompat/app/AlertController$f;->I:I

    .line 120
    iput p1, v7, Landroidx/appcompat/app/AlertController;->I:I

    .line 122
    iget-object p1, v2, Landroidx/appcompat/app/AlertController$f;->x:Landroid/content/DialogInterface$OnClickListener;

    .line 124
    if-eqz p1, :cond_6

    .line 126
    new-instance p1, Landroidx/appcompat/app/AlertController$f$c;

    .line 128
    invoke-direct {p1, p0, v7}, Landroidx/appcompat/app/AlertController$f$c;-><init>(Landroidx/appcompat/app/AlertController$f;Landroidx/appcompat/app/AlertController;)V

    .line 131
    invoke-virtual {v6, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 134
    goto :goto_3

    .line 135
    :cond_6
    iget-object p1, v2, Landroidx/appcompat/app/AlertController$f;->J:Landroid/content/DialogInterface$OnMultiChoiceClickListener;

    .line 137
    if-eqz p1, :cond_7

    .line 139
    new-instance p1, Landroidx/appcompat/app/AlertController$f$d;

    .line 141
    invoke-direct {p1, p0, v6, v7}, Landroidx/appcompat/app/AlertController$f$d;-><init>(Landroidx/appcompat/app/AlertController$f;Landroidx/appcompat/app/AlertController$RecycleListView;Landroidx/appcompat/app/AlertController;)V

    .line 144
    invoke-virtual {v6, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 147
    :cond_7
    :goto_3
    iget-object p1, v2, Landroidx/appcompat/app/AlertController$f;->O:Landroid/widget/AdapterView$OnItemSelectedListener;

    .line 149
    if-eqz p1, :cond_8

    .line 151
    invoke-virtual {v6, p1}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 154
    :cond_8
    iget-boolean p1, v2, Landroidx/appcompat/app/AlertController$f;->H:Z

    .line 156
    if-eqz p1, :cond_9

    .line 158
    const/4 p1, 0x1

    .line 159
    invoke-virtual {v6, p1}, Landroid/widget/AbsListView;->setChoiceMode(I)V

    .line 162
    goto :goto_4

    .line 163
    :cond_9
    iget-boolean p1, v2, Landroidx/appcompat/app/AlertController$f;->G:Z

    .line 165
    if-eqz p1, :cond_a

    .line 167
    const/4 p1, 0x2

    .line 168
    invoke-virtual {v6, p1}, Landroid/widget/AbsListView;->setChoiceMode(I)V

    .line 171
    :cond_a
    :goto_4
    iput-object v6, v7, Landroidx/appcompat/app/AlertController;->g:Landroid/widget/ListView;

    .line 173
    return-void
.end method


# virtual methods
.method public a(Landroidx/appcompat/app/AlertController;)V
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$f;->g:Landroid/view/View;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->n(Landroid/view/View;)V

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$f;->f:Ljava/lang/CharSequence;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->s(Ljava/lang/CharSequence;)V

    .line 16
    :cond_1
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$f;->d:Landroid/graphics/drawable/Drawable;

    .line 18
    if-eqz v0, :cond_2

    .line 20
    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->p(Landroid/graphics/drawable/Drawable;)V

    .line 23
    :cond_2
    iget v0, p0, Landroidx/appcompat/app/AlertController$f;->c:I

    .line 25
    if-eqz v0, :cond_3

    .line 27
    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->o(I)V

    .line 30
    :cond_3
    iget v0, p0, Landroidx/appcompat/app/AlertController$f;->e:I

    .line 32
    if-eqz v0, :cond_4

    .line 34
    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->d(I)I

    .line 37
    move-result v0

    .line 38
    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->o(I)V

    .line 41
    :cond_4
    :goto_0
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$f;->h:Ljava/lang/CharSequence;

    .line 43
    if-eqz v0, :cond_5

    .line 45
    invoke-virtual {p1, v0}, Landroidx/appcompat/app/AlertController;->q(Ljava/lang/CharSequence;)V

    .line 48
    :cond_5
    iget-object v3, p0, Landroidx/appcompat/app/AlertController$f;->i:Ljava/lang/CharSequence;

    .line 50
    if-nez v3, :cond_7

    .line 52
    iget-object v0, p0, Landroidx/appcompat/app/AlertController$f;->j:Landroid/graphics/drawable/Drawable;

    .line 54
    if-eqz v0, :cond_6

    .line 56
    goto :goto_1

    .line 57
    :cond_6
    move-object v7, p1

    .line 58
    goto :goto_2

    .line 59
    :cond_7
    :goto_1
    iget-object v4, p0, Landroidx/appcompat/app/AlertController$f;->k:Landroid/content/DialogInterface$OnClickListener;

    .line 61
    iget-object v6, p0, Landroidx/appcompat/app/AlertController$f;->j:Landroid/graphics/drawable/Drawable;

    .line 63
    const/4 v2, -0x1

    .line 64
    const/4 v5, 0x0

    .line 65
    move-object v1, p1

    .line 66
    invoke-virtual/range {v1 .. v6}, Landroidx/appcompat/app/AlertController;->l(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;Landroid/os/Message;Landroid/graphics/drawable/Drawable;)V

    .line 69
    move-object v7, v1

    .line 70
    :goto_2
    iget-object v9, p0, Landroidx/appcompat/app/AlertController$f;->l:Ljava/lang/CharSequence;

    .line 72
    if-nez v9, :cond_8

    .line 74
    iget-object p1, p0, Landroidx/appcompat/app/AlertController$f;->m:Landroid/graphics/drawable/Drawable;

    .line 76
    if-eqz p1, :cond_9

    .line 78
    :cond_8
    iget-object v10, p0, Landroidx/appcompat/app/AlertController$f;->n:Landroid/content/DialogInterface$OnClickListener;

    .line 80
    iget-object v12, p0, Landroidx/appcompat/app/AlertController$f;->m:Landroid/graphics/drawable/Drawable;

    .line 82
    const/4 v8, -0x2

    .line 83
    const/4 v11, 0x0

    .line 84
    invoke-virtual/range {v7 .. v12}, Landroidx/appcompat/app/AlertController;->l(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;Landroid/os/Message;Landroid/graphics/drawable/Drawable;)V

    .line 87
    :cond_9
    iget-object v9, p0, Landroidx/appcompat/app/AlertController$f;->o:Ljava/lang/CharSequence;

    .line 89
    if-nez v9, :cond_a

    .line 91
    iget-object p1, p0, Landroidx/appcompat/app/AlertController$f;->p:Landroid/graphics/drawable/Drawable;

    .line 93
    if-eqz p1, :cond_b

    .line 95
    :cond_a
    iget-object v10, p0, Landroidx/appcompat/app/AlertController$f;->q:Landroid/content/DialogInterface$OnClickListener;

    .line 97
    iget-object v12, p0, Landroidx/appcompat/app/AlertController$f;->p:Landroid/graphics/drawable/Drawable;

    .line 99
    const/4 v8, -0x3

    .line 100
    const/4 v11, 0x0

    .line 101
    invoke-virtual/range {v7 .. v12}, Landroidx/appcompat/app/AlertController;->l(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;Landroid/os/Message;Landroid/graphics/drawable/Drawable;)V

    .line 104
    :cond_b
    iget-object p1, p0, Landroidx/appcompat/app/AlertController$f;->v:[Ljava/lang/CharSequence;

    .line 106
    if-nez p1, :cond_c

    .line 108
    iget-object p1, p0, Landroidx/appcompat/app/AlertController$f;->K:Landroid/database/Cursor;

    .line 110
    if-nez p1, :cond_c

    .line 112
    iget-object p1, p0, Landroidx/appcompat/app/AlertController$f;->w:Landroid/widget/ListAdapter;

    .line 114
    if-eqz p1, :cond_d

    .line 116
    :cond_c
    invoke-direct {p0, v7}, Landroidx/appcompat/app/AlertController$f;->b(Landroidx/appcompat/app/AlertController;)V

    .line 119
    :cond_d
    iget-object v8, p0, Landroidx/appcompat/app/AlertController$f;->z:Landroid/view/View;

    .line 121
    if-eqz v8, :cond_f

    .line 123
    iget-boolean p1, p0, Landroidx/appcompat/app/AlertController$f;->E:Z

    .line 125
    if-eqz p1, :cond_e

    .line 127
    iget v9, p0, Landroidx/appcompat/app/AlertController$f;->A:I

    .line 129
    iget v10, p0, Landroidx/appcompat/app/AlertController$f;->B:I

    .line 131
    iget v11, p0, Landroidx/appcompat/app/AlertController$f;->C:I

    .line 133
    iget v12, p0, Landroidx/appcompat/app/AlertController$f;->D:I

    .line 135
    invoke-virtual/range {v7 .. v12}, Landroidx/appcompat/app/AlertController;->v(Landroid/view/View;IIII)V

    .line 138
    return-void

    .line 139
    :cond_e
    invoke-virtual {v7, v8}, Landroidx/appcompat/app/AlertController;->u(Landroid/view/View;)V

    .line 142
    return-void

    .line 143
    :cond_f
    iget p1, p0, Landroidx/appcompat/app/AlertController$f;->y:I

    .line 145
    if-eqz p1, :cond_10

    .line 147
    invoke-virtual {v7, p1}, Landroidx/appcompat/app/AlertController;->t(I)V

    .line 150
    :cond_10
    return-void
.end method
