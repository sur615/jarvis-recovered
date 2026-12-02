.class public final Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public final b:Landroid/graphics/Path;

.field public final c:Landroid/graphics/Paint;

.field public final d:Landroid/graphics/Paint;

.field public final e:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    const-string v0, "context"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    new-instance p1, Landroid/graphics/Path;

    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    iput-object p1, p0, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->b:Landroid/graphics/Path;

    new-instance p1, Landroid/graphics/Paint;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    const v1, 0x3fcccccd    # 1.6f

    invoke-virtual {p0, v1}, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->a(F)F

    move-result v1

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    sget-object v1, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    sget-object v2, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    iput-object p1, p0, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->c:Landroid/graphics/Paint;

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    const/high16 v0, 0x40900000    # 4.5f

    invoke-virtual {p0, v0}, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->a(F)F

    move-result v0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    iput-object p1, p0, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->d:Landroid/graphics/Paint;

    const-string p1, "#4FE3FF"

    invoke-static {p1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->e:I

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const v2, 0x7f04046e

    invoke-virtual {v1, v2, v0, p2}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget p2, v0, Landroid/util/TypedValue;->data:I

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result p2

    :goto_0
    iput p2, p0, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->e:I

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->b(II)V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void
.end method


# virtual methods
.method public final a(F)F
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    return p1
.end method

.method public final b(II)V
    .locals 21

    move-object/from16 v0, p0

    move/from16 v1, p1

    iget v2, v0, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->e:I

    if-lez v1, :cond_1

    if-gtz p2, :cond_0

    goto/16 :goto_0

    :cond_0
    int-to-float v1, v1

    const/16 v3, 0x32

    const/16 v4, 0xff

    invoke-static {v3, v4, v4, v4}, Landroid/graphics/Color;->argb(IIII)I

    move-result v6

    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    move-result v5

    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    move-result v7

    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    move-result v8

    const/16 v9, 0xa0

    invoke-static {v9, v5, v7, v8}, Landroid/graphics/Color;->argb(IIII)I

    move-result v7

    const/16 v5, 0xfa

    invoke-static {v5, v4, v4, v4}, Landroid/graphics/Color;->argb(IIII)I

    move-result v8

    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    move-result v5

    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    move-result v10

    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    move-result v11

    invoke-static {v9, v5, v10, v11}, Landroid/graphics/Color;->argb(IIII)I

    move-result v9

    invoke-static {v3, v4, v4, v4}, Landroid/graphics/Color;->argb(IIII)I

    move-result v10

    const/4 v11, 0x0

    const/4 v5, 0x0

    filled-new-array/range {v5 .. v11}, [I

    move-result-object v8

    const/4 v3, 0x7

    new-array v11, v3, [F

    fill-array-data v11, :array_0

    new-instance v12, Landroid/graphics/LinearGradient;

    sget-object v13, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    move-object v3, v12

    move v6, v1

    move-object v9, v11

    move-object v10, v13

    invoke-direct/range {v3 .. v10}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    iget-object v3, v0, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->c:Landroid/graphics/Paint;

    invoke-virtual {v3, v12}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    move-result v3

    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    move-result v4

    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    move-result v5

    const/16 v6, 0xf

    invoke-static {v6, v3, v4, v5}, Landroid/graphics/Color;->argb(IIII)I

    move-result v15

    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    move-result v3

    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    move-result v4

    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    move-result v5

    const/16 v7, 0x50

    invoke-static {v7, v3, v4, v5}, Landroid/graphics/Color;->argb(IIII)I

    move-result v16

    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    move-result v3

    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    move-result v4

    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    move-result v5

    const/16 v8, 0x8c

    invoke-static {v8, v3, v4, v5}, Landroid/graphics/Color;->argb(IIII)I

    move-result v17

    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    move-result v3

    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    move-result v4

    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    move-result v5

    invoke-static {v7, v3, v4, v5}, Landroid/graphics/Color;->argb(IIII)I

    move-result v18

    invoke-static {v2}, Landroid/graphics/Color;->red(I)I

    move-result v3

    invoke-static {v2}, Landroid/graphics/Color;->green(I)I

    move-result v4

    invoke-static {v2}, Landroid/graphics/Color;->blue(I)I

    move-result v2

    invoke-static {v6, v3, v4, v2}, Landroid/graphics/Color;->argb(IIII)I

    move-result v19

    const/16 v20, 0x0

    const/4 v14, 0x0

    filled-new-array/range {v14 .. v20}, [I

    move-result-object v8

    new-instance v2, Landroid/graphics/LinearGradient;

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v4, 0x0

    move-object v3, v2

    move v6, v1

    invoke-direct/range {v3 .. v10}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    iget-object v1, v0, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->d:Landroid/graphics/Paint;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    :cond_1
    :goto_0
    return-void

    nop

    :array_0
    .array-data 4
        0x0
        0x3e19999a    # 0.15f
        0x3ecccccd    # 0.4f
        0x3f000000    # 0.5f
        0x3f19999a    # 0.6f
        0x3f59999a    # 0.85f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 2

    const-string v0, "canvas"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    iget-object v0, p0, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->b:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->d:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    iget-object v1, p0, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->c:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_0
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 19

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    invoke-super/range {p0 .. p4}, Landroid/view/View;->onSizeChanged(IIII)V

    if-lez v1, :cond_1

    if-gtz v2, :cond_0

    goto :goto_0

    :cond_0
    int-to-float v3, v1

    int-to-float v4, v2

    iget-object v12, v0, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->b:Landroid/graphics/Path;

    invoke-virtual {v12}, Landroid/graphics/Path;->reset()V

    const/high16 v5, 0x40000000    # 2.0f

    div-float v13, v3, v5

    const/high16 v5, 0x40400000    # 3.0f

    invoke-virtual {v0, v5}, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->a(F)F

    move-result v5

    sub-float/2addr v4, v5

    const/high16 v5, 0x40f00000    # 7.5f

    invoke-virtual {v0, v5}, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->a(F)F

    move-result v5

    const/high16 v6, 0x41e80000    # 29.0f

    invoke-virtual {v0, v6}, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->a(F)F

    move-result v14

    const/high16 v6, 0x41400000    # 12.0f

    invoke-virtual {v0, v6}, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->a(F)F

    move-result v15

    const/high16 v6, 0x41600000    # 14.0f

    invoke-virtual {v0, v6}, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->a(F)F

    move-result v11

    sub-float v6, v13, v14

    sub-float v7, v6, v15

    invoke-virtual {v12, v11, v4}, Landroid/graphics/Path;->moveTo(FF)V

    invoke-virtual {v12, v7, v4}, Landroid/graphics/Path;->lineTo(FF)V

    const v7, 0x3f051eb8    # 0.52f

    mul-float v16, v14, v7

    sub-float v8, v13, v16

    sub-float v17, v4, v5

    move-object v5, v12

    move v7, v4

    move/from16 v9, v17

    move v10, v13

    move/from16 v18, v11

    move/from16 v11, v17

    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    add-float v8, v13, v14

    add-float v10, v8, v15

    add-float v6, v13, v16

    move/from16 v7, v17

    move v9, v4

    move v11, v4

    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    sub-float v3, v3, v18

    invoke-virtual {v12, v3, v4}, Landroid/graphics/Path;->lineTo(FF)V

    invoke-virtual/range {p0 .. p2}, Lcom/jarvis/assistant/ui/widget/CurvedDockLineView;->b(II)V

    :cond_1
    :goto_0
    return-void
.end method
