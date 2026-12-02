.class public LE0/p;
.super Lh/E;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lh/E;-><init>()V

    return-void
.end method


# virtual methods
.method public final R()Landroid/app/Dialog;
    .locals 6

    new-instance v0, LE0/o;

    invoke-virtual {p0}, Ld0/t;->i()Landroid/content/Context;

    move-result-object v1

    iget v2, p0, Ld0/m;->a0:I

    const/4 v3, 0x1

    if-nez v2, :cond_1

    new-instance v2, Landroid/util/TypedValue;

    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v4

    const v5, 0x7f04007b

    invoke-virtual {v4, v5, v2, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v4

    if-eqz v4, :cond_0

    iget v2, v2, Landroid/util/TypedValue;->resourceId:I

    goto :goto_0

    :cond_0
    const v2, 0x7f110224

    :cond_1
    :goto_0
    invoke-direct {v0, v1, v2}, Lh/D;-><init>(Landroid/content/Context;I)V

    iput-boolean v3, v0, LE0/o;->k:Z

    iput-boolean v3, v0, LE0/o;->l:Z

    new-instance v1, LE0/m;

    invoke-direct {v1, v0}, LE0/m;-><init>(LE0/o;)V

    iput-object v1, v0, LE0/o;->q:LE0/m;

    invoke-virtual {v0}, Lh/D;->f()Lh/p;

    move-result-object v1

    invoke-virtual {v1, v3}, Lh/p;->g(I)Z

    invoke-virtual {v0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const v2, 0x7f0401a1

    filled-new-array {v2}, [I

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    iput-boolean v1, v0, LE0/o;->o:Z

    return-object v0
.end method
