.class public final LB/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$ClassLoaderCreator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LB/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LB/g;->a:I

    packed-switch v0, :pswitch_data_0

    .line 12
    new-instance v0, Ln/a1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Ln/a1;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 13
    :pswitch_0
    new-instance v0, Ll0/e0;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Ll0/e0;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 14
    :pswitch_1
    new-instance v0, LX0/B;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LX0/B;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    :pswitch_2
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object p1

    if-nez p1, :cond_0

    .line 16
    sget-object p1, LX/b;->c:LX/a;

    return-object p1

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "superState must be null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 18
    :pswitch_3
    new-instance v0, LV0/d;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LV0/d;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 19
    :pswitch_4
    new-instance v0, LO0/a;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LO0/a;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 20
    :pswitch_5
    new-instance v0, LF0/b;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LF0/b;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 21
    :pswitch_6
    new-instance v0, LE0/g;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LE0/g;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 22
    :pswitch_7
    new-instance v0, LB/h;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LB/h;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final createFromParcel(Landroid/os/Parcel;Ljava/lang/ClassLoader;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LB/g;->a:I

    packed-switch v0, :pswitch_data_0

    .line 1
    new-instance v0, Ln/a1;

    invoke-direct {v0, p1, p2}, Ln/a1;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 2
    :pswitch_0
    new-instance v0, Ll0/e0;

    invoke-direct {v0, p1, p2}, Ll0/e0;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 3
    :pswitch_1
    new-instance v0, LX0/B;

    invoke-direct {v0, p1, p2}, LX0/B;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 4
    :pswitch_2
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    move-result-object p1

    if-nez p1, :cond_0

    .line 5
    sget-object p1, LX/b;->c:LX/a;

    return-object p1

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "superState must be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 7
    :pswitch_3
    new-instance v0, LV0/d;

    invoke-direct {v0, p1, p2}, LV0/d;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 8
    :pswitch_4
    new-instance v0, LO0/a;

    invoke-direct {v0, p1, p2}, LO0/a;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 9
    :pswitch_5
    new-instance v0, LF0/b;

    invoke-direct {v0, p1, p2}, LF0/b;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 10
    :pswitch_6
    new-instance v0, LE0/g;

    invoke-direct {v0, p1, p2}, LE0/g;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    .line 11
    :pswitch_7
    new-instance v0, LB/h;

    invoke-direct {v0, p1, p2}, LB/h;-><init>(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final newArray(I)[Ljava/lang/Object;
    .locals 1

    iget v0, p0, LB/g;->a:I

    packed-switch v0, :pswitch_data_0

    new-array p1, p1, [Ln/a1;

    return-object p1

    :pswitch_0
    new-array p1, p1, [Ll0/e0;

    return-object p1

    :pswitch_1
    new-array p1, p1, [LX0/B;

    return-object p1

    :pswitch_2
    new-array p1, p1, [LX/b;

    return-object p1

    :pswitch_3
    new-array p1, p1, [LV0/d;

    return-object p1

    :pswitch_4
    new-array p1, p1, [LO0/a;

    return-object p1

    :pswitch_5
    new-array p1, p1, [LF0/b;

    return-object p1

    :pswitch_6
    new-array p1, p1, [LE0/g;

    return-object p1

    :pswitch_7
    new-array p1, p1, [LB/h;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
