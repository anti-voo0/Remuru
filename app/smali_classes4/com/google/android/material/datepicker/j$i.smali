.class Lcom/google/android/material/datepicker/j$i;
.super Landroidx/recyclerview/widget/RecyclerView$o;
.source "MaterialCalendar.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/j;->v()Landroidx/recyclerview/widget/RecyclerView$o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field private final a:Ljava/util/Calendar;

.field private final b:Ljava/util/Calendar;

.field final synthetic c:Lcom/google/android/material/datepicker/j;


# direct methods
.method constructor <init>(Lcom/google/android/material/datepicker/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/google/android/material/datepicker/j$i;->c:Lcom/google/android/material/datepicker/j;

    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$o;-><init>()V

    .line 6
    invoke-static {}, Lcom/google/android/material/datepicker/z;->x()Ljava/util/Calendar;

    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/google/android/material/datepicker/j$i;->a:Ljava/util/Calendar;

    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-static {p1}, Lcom/google/android/material/datepicker/z;->y(Ljava/util/Calendar;)Ljava/util/Calendar;

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lcom/google/android/material/datepicker/j$i;->b:Ljava/util/Calendar;

    .line 19
    return-void
.end method


# virtual methods
.method public onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V
    .locals 22
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/recyclerview/widget/RecyclerView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/recyclerview/widget/RecyclerView$a0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->t0()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 6
    move-result-object v1

    .line 7
    instance-of v1, v1, Lcom/google/android/material/datepicker/a0;

    .line 9
    if-eqz v1, :cond_6

    .line 11
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 14
    move-result-object v1

    .line 15
    instance-of v1, v1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 17
    if-nez v1, :cond_0

    .line 19
    goto/16 :goto_6

    .line 21
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->t0()Landroidx/recyclerview/widget/RecyclerView$h;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/google/android/material/datepicker/a0;

    .line 27
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->M0()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 33
    iget-object v3, v0, Lcom/google/android/material/datepicker/j$i;->c:Lcom/google/android/material/datepicker/j;

    .line 35
    invoke-static {v3}, Lcom/google/android/material/datepicker/j;->m(Lcom/google/android/material/datepicker/j;)Lcom/google/android/material/datepicker/DateSelector;

    .line 38
    move-result-object v3

    .line 39
    invoke-interface {v3}, Lcom/google/android/material/datepicker/DateSelector;->A3()Ljava/util/Collection;

    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Ljava/util/ArrayList;

    .line 45
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 48
    move-result v4

    .line 49
    const/4 v6, 0x0

    .line 50
    :cond_1
    :goto_0
    if-ge v6, v4, :cond_6

    .line 52
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    move-result-object v7

    .line 56
    add-int/lit8 v6, v6, 0x1

    .line 58
    check-cast v7, Landroidx/core/util/p;

    .line 60
    iget-object v8, v7, Landroidx/core/util/p;->a:Ljava/lang/Object;

    .line 62
    if-eqz v8, :cond_1

    .line 64
    iget-object v9, v7, Landroidx/core/util/p;->b:Ljava/lang/Object;

    .line 66
    if-nez v9, :cond_2

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    iget-object v9, v0, Lcom/google/android/material/datepicker/j$i;->a:Ljava/util/Calendar;

    .line 71
    check-cast v8, Ljava/lang/Long;

    .line 73
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 76
    move-result-wide v10

    .line 77
    invoke-virtual {v9, v10, v11}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 80
    iget-object v8, v0, Lcom/google/android/material/datepicker/j$i;->b:Ljava/util/Calendar;

    .line 82
    iget-object v7, v7, Landroidx/core/util/p;->b:Ljava/lang/Object;

    .line 84
    check-cast v7, Ljava/lang/Long;

    .line 86
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 89
    move-result-wide v9

    .line 90
    invoke-virtual {v8, v9, v10}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 93
    iget-object v7, v0, Lcom/google/android/material/datepicker/j$i;->a:Ljava/util/Calendar;

    .line 95
    const/4 v8, 0x1

    .line 96
    invoke-virtual {v7, v8}, Ljava/util/Calendar;->get(I)I

    .line 99
    move-result v7

    .line 100
    invoke-virtual {v1, v7}, Lcom/google/android/material/datepicker/a0;->d(I)I

    .line 103
    move-result v7

    .line 104
    iget-object v9, v0, Lcom/google/android/material/datepicker/j$i;->b:Ljava/util/Calendar;

    .line 106
    invoke-virtual {v9, v8}, Ljava/util/Calendar;->get(I)I

    .line 109
    move-result v8

    .line 110
    invoke-virtual {v1, v8}, Lcom/google/android/material/datepicker/a0;->d(I)I

    .line 113
    move-result v8

    .line 114
    invoke-virtual {v2, v7}, Landroidx/recyclerview/widget/LinearLayoutManager;->O(I)Landroid/view/View;

    .line 117
    move-result-object v9

    .line 118
    invoke-virtual {v2, v8}, Landroidx/recyclerview/widget/LinearLayoutManager;->O(I)Landroid/view/View;

    .line 121
    move-result-object v10

    .line 122
    invoke-virtual {v2}, Landroidx/recyclerview/widget/GridLayoutManager;->H3()I

    .line 125
    move-result v11

    .line 126
    div-int/2addr v7, v11

    .line 127
    invoke-virtual {v2}, Landroidx/recyclerview/widget/GridLayoutManager;->H3()I

    .line 130
    move-result v11

    .line 131
    div-int/2addr v8, v11

    .line 132
    move v11, v7

    .line 133
    :goto_1
    if-gt v11, v8, :cond_1

    .line 135
    invoke-virtual {v2}, Landroidx/recyclerview/widget/GridLayoutManager;->H3()I

    .line 138
    move-result v12

    .line 139
    mul-int/2addr v12, v11

    .line 140
    invoke-virtual {v2, v12}, Landroidx/recyclerview/widget/LinearLayoutManager;->O(I)Landroid/view/View;

    .line 143
    move-result-object v12

    .line 144
    if-nez v12, :cond_3

    .line 146
    goto :goto_5

    .line 147
    :cond_3
    invoke-virtual {v12}, Landroid/view/View;->getTop()I

    .line 150
    move-result v13

    .line 151
    iget-object v14, v0, Lcom/google/android/material/datepicker/j$i;->c:Lcom/google/android/material/datepicker/j;

    .line 153
    invoke-static {v14}, Lcom/google/android/material/datepicker/j;->p(Lcom/google/android/material/datepicker/j;)Lcom/google/android/material/datepicker/b;

    .line 156
    move-result-object v14

    .line 157
    iget-object v14, v14, Lcom/google/android/material/datepicker/b;->d:Lcom/google/android/material/datepicker/a;

    .line 159
    invoke-virtual {v14}, Lcom/google/android/material/datepicker/a;->f()I

    .line 162
    move-result v14

    .line 163
    add-int/2addr v13, v14

    .line 164
    invoke-virtual {v12}, Landroid/view/View;->getBottom()I

    .line 167
    move-result v12

    .line 168
    iget-object v14, v0, Lcom/google/android/material/datepicker/j$i;->c:Lcom/google/android/material/datepicker/j;

    .line 170
    invoke-static {v14}, Lcom/google/android/material/datepicker/j;->p(Lcom/google/android/material/datepicker/j;)Lcom/google/android/material/datepicker/b;

    .line 173
    move-result-object v14

    .line 174
    iget-object v14, v14, Lcom/google/android/material/datepicker/b;->d:Lcom/google/android/material/datepicker/a;

    .line 176
    invoke-virtual {v14}, Lcom/google/android/material/datepicker/a;->b()I

    .line 179
    move-result v14

    .line 180
    sub-int/2addr v12, v14

    .line 181
    if-ne v11, v7, :cond_4

    .line 183
    if-eqz v9, :cond_4

    .line 185
    invoke-virtual {v9}, Landroid/view/View;->getLeft()I

    .line 188
    move-result v14

    .line 189
    invoke-virtual {v9}, Landroid/view/View;->getWidth()I

    .line 192
    move-result v15

    .line 193
    div-int/lit8 v15, v15, 0x2

    .line 195
    add-int/2addr v15, v14

    .line 196
    goto :goto_2

    .line 197
    :cond_4
    const/4 v15, 0x0

    .line 198
    :goto_2
    if-ne v11, v8, :cond_5

    .line 200
    if-eqz v10, :cond_5

    .line 202
    invoke-virtual {v10}, Landroid/view/View;->getLeft()I

    .line 205
    move-result v14

    .line 206
    invoke-virtual {v10}, Landroid/view/View;->getWidth()I

    .line 209
    move-result v16

    .line 210
    div-int/lit8 v16, v16, 0x2

    .line 212
    add-int v16, v16, v14

    .line 214
    :goto_3
    move/from16 v14, v16

    .line 216
    goto :goto_4

    .line 217
    :cond_5
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getWidth()I

    .line 220
    move-result v16

    .line 221
    goto :goto_3

    .line 222
    :goto_4
    int-to-float v15, v15

    .line 223
    int-to-float v13, v13

    .line 224
    int-to-float v14, v14

    .line 225
    int-to-float v12, v12

    .line 226
    iget-object v5, v0, Lcom/google/android/material/datepicker/j$i;->c:Lcom/google/android/material/datepicker/j;

    .line 228
    invoke-static {v5}, Lcom/google/android/material/datepicker/j;->p(Lcom/google/android/material/datepicker/j;)Lcom/google/android/material/datepicker/b;

    .line 231
    move-result-object v5

    .line 232
    iget-object v5, v5, Lcom/google/android/material/datepicker/b;->h:Landroid/graphics/Paint;

    .line 234
    move-object/from16 v16, p1

    .line 236
    move-object/from16 v21, v5

    .line 238
    move/from16 v20, v12

    .line 240
    move/from16 v18, v13

    .line 242
    move/from16 v19, v14

    .line 244
    move/from16 v17, v15

    .line 246
    invoke-virtual/range {v16 .. v21}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 249
    :goto_5
    add-int/lit8 v11, v11, 0x1

    .line 251
    goto :goto_1

    .line 252
    :cond_6
    :goto_6
    return-void
.end method
