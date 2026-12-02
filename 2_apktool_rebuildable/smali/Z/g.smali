.class public abstract LZ/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw2/d;


# instance fields
.field public final synthetic b:I

.field public c:I

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LZ/i;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LZ/g;->b:I

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 10
    iput v0, p0, LZ/g;->c:I

    .line 11
    new-instance v0, LZ/d;

    invoke-direct {v0}, LZ/d;-><init>()V

    iput-object v0, p0, LZ/g;->e:Ljava/lang/Object;

    .line 12
    iput-object p1, p0, LZ/g;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lb2/i;ILv2/a;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LZ/g;->b:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LZ/g;->d:Ljava/lang/Object;

    .line 3
    iput p2, p0, LZ/g;->c:I

    .line 4
    iput-object p3, p0, LZ/g;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ll0/V;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LZ/g;->b:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, -0x80000000

    .line 6
    iput v0, p0, LZ/g;->c:I

    .line 7
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, LZ/g;->e:Ljava/lang/Object;

    .line 8
    iput-object p1, p0, LZ/g;->d:Ljava/lang/Object;

    return-void
.end method

.method public static b(Ll0/V;I)LZ/g;
    .locals 1

    if-eqz p1, :cond_1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    new-instance p1, Ll0/I;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, Ll0/I;-><init>(Ll0/V;I)V

    return-object p1

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "invalid orientation"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    new-instance p1, Ll0/I;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, Ll0/I;-><init>(Ll0/V;I)V

    return-object p1
.end method


# virtual methods
.method public abstract a(Lv2/u;Lb2/d;)Ljava/lang/Object;
.end method

.method public abstract c(Landroid/view/View;)I
.end method

.method public abstract d(Landroid/view/View;)I
.end method

.method public abstract e(Landroid/view/View;)I
.end method

.method public abstract f(Landroid/view/View;)I
.end method

.method public abstract g()I
.end method

.method public h(Lw2/e;Lb2/d;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lx2/e;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p0, v1}, Lx2/e;-><init>(Lw2/e;LZ/g;Lb2/d;)V

    check-cast p2, Ld2/c;

    invoke-static {v0, p2}, Lt2/v;->f(Lk2/p;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lc2/a;->b:Lc2/a;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, LX1/j;->a:LX1/j;

    :goto_0
    return-object p1
.end method

.method public abstract i()I
.end method

.method public abstract j()I
.end method

.method public abstract k()I
.end method

.method public abstract l()I
.end method

.method public abstract m()I
.end method

.method public abstract n()I
.end method

.method public o()I
    .locals 2

    const/high16 v0, -0x80000000

    iget v1, p0, LZ/g;->c:I

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LZ/g;->n()I

    move-result v0

    iget v1, p0, LZ/g;->c:I

    sub-int/2addr v0, v1

    :goto_0
    return v0
.end method

.method public abstract p(Landroid/view/View;)I
.end method

.method public abstract q(Landroid/view/View;)I
.end method

.method public abstract r(I)V
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    iget v0, p0, LZ/g;->b:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v1, Ljava/util/ArrayList;

    const/4 v0, 0x4

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    sget-object v0, Lb2/j;->b:Lb2/j;

    iget-object v2, p0, LZ/g;->d:Ljava/lang/Object;

    check-cast v2, Lb2/i;

    if-eq v2, v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "context="

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    const/4 v0, -0x3

    iget v2, p0, LZ/g;->c:I

    if-eq v2, v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "capacity="

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    sget-object v0, Lv2/a;->b:Lv2/a;

    iget-object v2, p0, LZ/g;->e:Ljava/lang/Object;

    check-cast v2, Lv2/a;

    if-eq v2, v0, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "onBufferOverflow="

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x5b

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-string v2, ", "

    const/4 v3, 0x0

    const/16 v6, 0x3e

    invoke-static/range {v1 .. v6}, LY1/i;->u0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk2/l;I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x5d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
