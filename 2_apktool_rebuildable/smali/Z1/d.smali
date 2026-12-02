.class public final LZ1/d;
.super LP/B;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements Ll2/a;


# instance fields
.field public final synthetic f:I


# direct methods
.method public constructor <init>(LZ1/f;I)V
    .locals 0

    iput p2, p0, LZ1/d;->f:I

    const-string p2, "map"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP/B;->e:Ljava/lang/Object;

    const/4 p2, -0x1

    iput p2, p0, LP/B;->c:I

    iget p1, p1, LZ1/f;->i:I

    iput p1, p0, LP/B;->d:I

    invoke-virtual {p0}, LP/B;->e()V

    return-void
.end method


# virtual methods
.method public final next()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LZ1/d;->f:I

    packed-switch v0, :pswitch_data_0

    invoke-virtual {p0}, LP/B;->b()V

    iget v0, p0, LP/B;->b:I

    iget-object v1, p0, LP/B;->e:Ljava/lang/Object;

    check-cast v1, LZ1/f;

    iget v2, v1, LZ1/f;->g:I

    if-ge v0, v2, :cond_0

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, LP/B;->b:I

    iput v0, p0, LP/B;->c:I

    iget-object v0, v1, LZ1/f;->c:[Ljava/lang/Object;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget v1, p0, LP/B;->c:I

    aget-object v0, v0, v1

    invoke-virtual {p0}, LP/B;->e()V

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_0
    invoke-virtual {p0}, LP/B;->b()V

    iget v0, p0, LP/B;->b:I

    iget-object v1, p0, LP/B;->e:Ljava/lang/Object;

    check-cast v1, LZ1/f;

    iget v2, v1, LZ1/f;->g:I

    if-ge v0, v2, :cond_1

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, LP/B;->b:I

    iput v0, p0, LP/B;->c:I

    iget-object v1, v1, LZ1/f;->b:[Ljava/lang/Object;

    aget-object v0, v1, v0

    invoke-virtual {p0}, LP/B;->e()V

    return-object v0

    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_1
    invoke-virtual {p0}, LP/B;->b()V

    iget v0, p0, LP/B;->b:I

    iget-object v1, p0, LP/B;->e:Ljava/lang/Object;

    check-cast v1, LZ1/f;

    iget v2, v1, LZ1/f;->g:I

    if-ge v0, v2, :cond_2

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, LP/B;->b:I

    iput v0, p0, LP/B;->c:I

    new-instance v2, LZ1/e;

    invoke-direct {v2, v1, v0}, LZ1/e;-><init>(LZ1/f;I)V

    invoke-virtual {p0}, LP/B;->e()V

    return-object v2

    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
