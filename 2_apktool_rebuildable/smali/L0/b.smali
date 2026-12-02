.class public final LL0/b;
.super LE0/e;
.source "SourceFile"


# instance fields
.field public final d:LU0/g;

.field public final e:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const v2, 0x7f0402d4

    invoke-static {v1, v2}, La/a;->L(Landroid/content/Context;I)Landroid/util/TypedValue;

    move-result-object v3

    const/4 v4, 0x0

    if-nez v3, :cond_0

    move v3, v4

    goto :goto_0

    :cond_0
    iget v3, v3, Landroid/util/TypedValue;->data:I

    :goto_0
    const/4 v5, 0x0

    const v6, 0x7f04002b

    const v7, 0x7f11012c

    invoke-static {v1, v5, v6, v7}, LZ0/a;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroid/content/Context;

    move-result-object v8

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    new-instance v9, Ll/c;

    invoke-direct {v9, v8, v3}, Ll/c;-><init>(Landroid/content/Context;I)V

    move-object v8, v9

    :goto_1
    invoke-static {v1, v2}, La/a;->L(Landroid/content/Context;I)Landroid/util/TypedValue;

    move-result-object v1

    if-nez v1, :cond_2

    move v1, v4

    goto :goto_2

    :cond_2
    iget v1, v1, Landroid/util/TypedValue;->data:I

    :goto_2
    invoke-direct {v0, v8, v1}, LE0/e;-><init>(Landroid/content/Context;I)V

    iget-object v1, v0, LE0/e;->c:Ljava/lang/Object;

    check-cast v1, Lh/b;

    iget-object v1, v1, Lh/b;->a:Landroid/view/ContextThemeWrapper;

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v2

    sget-object v3, Lz0/a;->j:[I

    new-array v13, v4, [I

    const/4 v14, 0x0

    const v15, 0x7f04002b

    const v12, 0x7f11012c

    invoke-static {v1, v14, v15, v12}, LO0/k;->a(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    move-object v8, v1

    move-object v9, v14

    move-object v10, v3

    move v11, v15

    move/from16 p1, v12

    invoke-static/range {v8 .. v13}, LO0/k;->b(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)V

    move/from16 v8, p1

    invoke-virtual {v1, v14, v3, v15, v8}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v8

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    const v10, 0x7f070248

    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v9

    const/4 v10, 0x2

    invoke-virtual {v8, v10, v9}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v9

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v10

    const v11, 0x7f070249

    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v10

    const/4 v11, 0x3

    invoke-virtual {v8, v11, v10}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v10

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v11

    const v12, 0x7f070247

    invoke-virtual {v11, v12}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v11

    const/4 v12, 0x1

    invoke-virtual {v8, v12, v11}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v11

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v13

    const v14, 0x7f070246

    invoke-virtual {v13, v14}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v13

    invoke-virtual {v8, v4, v13}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v4

    invoke-virtual {v8}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v8}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v8

    invoke-virtual {v8}, Landroid/content/res/Configuration;->getLayoutDirection()I

    move-result v8

    if-ne v8, v12, :cond_3

    move/from16 v16, v11

    move v11, v9

    move/from16 v9, v16

    :cond_3
    new-instance v8, Landroid/graphics/Rect;

    invoke-direct {v8, v9, v10, v11, v4}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-object v8, v0, LL0/b;->e:Landroid/graphics/Rect;

    const-class v4, LL0/b;

    invoke-virtual {v4}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v4

    const v8, 0x7f040120

    invoke-static {v1, v8, v4}, La/a;->N(Landroid/content/Context;ILjava/lang/String;)Landroid/util/TypedValue;

    move-result-object v4

    iget v8, v4, Landroid/util/TypedValue;->resourceId:I

    if-eqz v8, :cond_4

    invoke-static {v1, v8}, LE/b;->a(Landroid/content/Context;I)I

    move-result v4

    goto :goto_3

    :cond_4
    iget v4, v4, Landroid/util/TypedValue;->data:I

    :goto_3
    invoke-virtual {v1, v5, v3, v6, v7}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v3

    const/4 v8, 0x4

    invoke-virtual {v3, v8, v4}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v4

    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    new-instance v3, LU0/g;

    invoke-direct {v3, v1, v5, v6, v7}, LU0/g;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    invoke-virtual {v3, v1}, LU0/g;->i(Landroid/content/Context;)V

    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    move-result-object v1

    invoke-virtual {v3, v1}, LU0/g;->l(Landroid/content/res/ColorStateList;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1c

    if-lt v1, v4, :cond_5

    new-instance v1, Landroid/util/TypedValue;

    invoke-direct {v1}, Landroid/util/TypedValue;-><init>()V

    const v4, 0x1010571

    invoke-virtual {v2, v4, v1, v12}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget-object v2, v0, LE0/e;->c:Ljava/lang/Object;

    check-cast v2, Lh/b;

    iget-object v2, v2, Lh/b;->a:Landroid/view/ContextThemeWrapper;

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/util/TypedValue;->getDimension(Landroid/util/DisplayMetrics;)F

    move-result v2

    iget v1, v1, Landroid/util/TypedValue;->type:I

    const/4 v4, 0x5

    if-ne v1, v4, :cond_5

    const/4 v1, 0x0

    cmpl-float v1, v2, v1

    if-ltz v1, :cond_5

    iget-object v1, v3, LU0/g;->b:LU0/f;

    iget-object v1, v1, LU0/f;->a:LU0/j;

    invoke-virtual {v1}, LU0/j;->e()LL1/b;

    move-result-object v1

    new-instance v4, LU0/a;

    invoke-direct {v4, v2}, LU0/a;-><init>(F)V

    iput-object v4, v1, LL1/b;->e:Ljava/lang/Object;

    new-instance v4, LU0/a;

    invoke-direct {v4, v2}, LU0/a;-><init>(F)V

    iput-object v4, v1, LL1/b;->f:Ljava/lang/Object;

    new-instance v4, LU0/a;

    invoke-direct {v4, v2}, LU0/a;-><init>(F)V

    iput-object v4, v1, LL1/b;->g:Ljava/lang/Object;

    new-instance v4, LU0/a;

    invoke-direct {v4, v2}, LU0/a;-><init>(F)V

    iput-object v4, v1, LL1/b;->h:Ljava/lang/Object;

    invoke-virtual {v1}, LL1/b;->a()LU0/j;

    move-result-object v1

    invoke-virtual {v3, v1}, LU0/g;->setShapeAppearanceModel(LU0/j;)V

    :cond_5
    iput-object v3, v0, LL0/b;->d:LU0/g;

    return-void
.end method


# virtual methods
.method public final a()Lh/f;
    .locals 11

    invoke-super {p0}, LE0/e;->a()Lh/f;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v2

    iget-object v4, p0, LL0/b;->d:LU0/g;

    if-eqz v4, :cond_0

    sget-object v3, LP/P;->a:Ljava/util/WeakHashMap;

    invoke-static {v2}, LP/E;->i(Landroid/view/View;)F

    move-result v3

    invoke-virtual {v4, v3}, LU0/g;->k(F)V

    :cond_0
    new-instance v9, Landroid/graphics/drawable/InsetDrawable;

    iget-object v10, p0, LL0/b;->e:Landroid/graphics/Rect;

    iget v5, v10, Landroid/graphics/Rect;->left:I

    iget v6, v10, Landroid/graphics/Rect;->top:I

    iget v7, v10, Landroid/graphics/Rect;->right:I

    iget v8, v10, Landroid/graphics/Rect;->bottom:I

    move-object v3, v9

    invoke-direct/range {v3 .. v8}, Landroid/graphics/drawable/InsetDrawable;-><init>(Landroid/graphics/drawable/Drawable;IIII)V

    invoke-virtual {v1, v9}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    new-instance v1, LL0/a;

    invoke-direct {v1, v0, v10}, LL0/a;-><init>(Landroid/app/Dialog;Landroid/graphics/Rect;)V

    invoke-virtual {v2, v1}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    return-object v0
.end method

.method public final e(Ljava/lang/String;Landroid/content/DialogInterface$OnClickListener;)V
    .locals 1

    iget-object v0, p0, LE0/e;->c:Ljava/lang/Object;

    check-cast v0, Lh/b;

    iput-object p1, v0, Lh/b;->g:Ljava/lang/String;

    iput-object p2, v0, Lh/b;->h:Landroid/content/DialogInterface$OnClickListener;

    return-void
.end method
