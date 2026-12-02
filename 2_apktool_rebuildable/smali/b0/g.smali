.class public final Lb0/g;
.super LK2/l;
.source "SourceFile"


# instance fields
.field public final c:Lb0/f;


# direct methods
.method public constructor <init>(Landroid/widget/TextView;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lb0/f;

    invoke-direct {v0, p1}, Lb0/f;-><init>(Landroid/widget/TextView;)V

    iput-object v0, p0, Lb0/g;->c:Lb0/f;

    return-void
.end method


# virtual methods
.method public final B0(Z)V
    .locals 1

    sget-object v0, LZ/j;->k:LZ/j;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, Lb0/g;->c:Lb0/f;

    invoke-virtual {v0, p1}, Lb0/f;->B0(Z)V

    return-void
.end method

.method public final D0(Z)V
    .locals 2

    sget-object v0, LZ/j;->k:LZ/j;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lb0/g;->c:Lb0/f;

    if-nez v0, :cond_1

    iput-boolean p1, v1, Lb0/f;->e:Z

    goto :goto_1

    :cond_1
    invoke-virtual {v1, p1}, Lb0/f;->D0(Z)V

    :goto_1
    return-void
.end method

.method public final J0(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod;
    .locals 1

    sget-object v0, LZ/j;->k:LZ/j;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    return-object p1

    :cond_1
    iget-object v0, p0, Lb0/g;->c:Lb0/f;

    invoke-virtual {v0, p1}, Lb0/f;->J0(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod;

    move-result-object p1

    return-object p1
.end method

.method public final e0([Landroid/text/InputFilter;)[Landroid/text/InputFilter;
    .locals 1

    sget-object v0, LZ/j;->k:LZ/j;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    return-object p1

    :cond_1
    iget-object v0, p0, Lb0/g;->c:Lb0/f;

    invoke-virtual {v0, p1}, Lb0/f;->e0([Landroid/text/InputFilter;)[Landroid/text/InputFilter;

    move-result-object p1

    return-object p1
.end method

.method public final l0()Z
    .locals 1

    iget-object v0, p0, Lb0/g;->c:Lb0/f;

    iget-boolean v0, v0, Lb0/f;->e:Z

    return v0
.end method
