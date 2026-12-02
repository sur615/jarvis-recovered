.class public final Ly2/x;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# static fields
.field public static final c:Ly2/x;

.field public static final d:Ly2/x;

.field public static final e:Ly2/x;


# instance fields
.field public final synthetic b:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Ly2/x;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ly2/x;-><init>(II)V

    sput-object v0, Ly2/x;->c:Ly2/x;

    new-instance v0, Ly2/x;

    const/4 v1, 0x2

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Ly2/x;-><init>(II)V

    sput-object v0, Ly2/x;->d:Ly2/x;

    new-instance v0, Ly2/x;

    const/4 v1, 0x2

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Ly2/x;-><init>(II)V

    sput-object v0, Ly2/x;->e:Ly2/x;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, Ly2/x;->b:I

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Ly2/x;->b:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ly2/B;

    check-cast p2, Lb2/g;

    instance-of v0, p2, Ly2/y;

    if-eqz v0, :cond_0

    check-cast p2, Ly2/y;

    iget-object v0, p1, Ly2/B;->a:Lb2/i;

    invoke-virtual {p2, v0}, Ly2/y;->d(Lb2/i;)Ljava/lang/Object;

    move-result-object v0

    iget v1, p1, Ly2/B;->d:I

    iget-object v2, p1, Ly2/B;->b:[Ljava/lang/Object;

    aput-object v0, v2, v1

    add-int/lit8 v0, v1, 0x1

    iput v0, p1, Ly2/B;->d:I

    iget-object v0, p1, Ly2/B;->c:[Ly2/y;

    aput-object p2, v0, v1

    :cond_0
    return-object p1

    :pswitch_0
    check-cast p1, Ly2/y;

    check-cast p2, Lb2/g;

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    instance-of p1, p2, Ly2/y;

    if-eqz p1, :cond_2

    check-cast p2, Ly2/y;

    move-object p1, p2

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    return-object p1

    :pswitch_1
    check-cast p2, Lb2/g;

    instance-of v0, p2, Ly2/y;

    if-eqz v0, :cond_6

    instance-of v0, p1, Ljava/lang/Integer;

    if-eqz v0, :cond_3

    check-cast p1, Ljava/lang/Integer;

    goto :goto_1

    :cond_3
    const/4 p1, 0x0

    :goto_1
    const/4 v0, 0x1

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_2

    :cond_4
    move p1, v0

    :goto_2
    if-nez p1, :cond_5

    move-object p1, p2

    goto :goto_3

    :cond_5
    add-int/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    :cond_6
    :goto_3
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
