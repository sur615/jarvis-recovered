.class public final LD1/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Ljava/lang/Object;


# instance fields
.field public final a:Lcom/jarvis/assistant/JarvisApp;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    const-string v0, "mother"

    const-string v1, "mummy"

    const-string v2, "mom"

    const-string v3, "maa"

    const-string v4, "ammi"

    filled-new-array {v2, v0, v1, v3, v4}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v3, LX1/d;

    invoke-direct {v3, v2, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "father"

    const-string v1, "papa"

    const-string v2, "dad"

    const-string v4, "daddy"

    const-string v5, "abbu"

    filled-new-array {v2, v0, v1, v4, v5}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v4, LX1/d;

    invoke-direct {v4, v2, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "brother"

    const-string v1, "bro"

    const-string v2, "bhai"

    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v5, LX1/d;

    invoke-direct {v5, v1, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "sister"

    const-string v1, "sis"

    const-string v2, "didi"

    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v6, LX1/d;

    invoke-direct {v6, v1, v0}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "wife"

    const-string v1, "biwi"

    const-string v2, "darling"

    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    new-instance v7, LX1/d;

    invoke-direct {v7, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "husband"

    const-string v1, "hubby"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    new-instance v8, LX1/d;

    invoke-direct {v8, v0, v1}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array/range {v3 .. v8}, [LX1/d;

    move-result-object v0

    invoke-static {v0}, LY1/v;->v0([LX1/d;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, LD1/f;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/jarvis/assistant/JarvisApp;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LD1/f;->a:Lcom/jarvis/assistant/JarvisApp;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)La/a;
    .locals 20

    const-string v0, "query"

    move-object/from16 v1, p1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v2, p0

    iget-object v0, v2, LD1/f;->a:Lcom/jarvis/assistant/JarvisApp;

    const-string v3, "android.permission.READ_CONTACTS"

    invoke-static {v0, v3}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    const-string v4, "ContactResolver"

    if-nez v3, :cond_32

    invoke-static/range {p1 .. p1}, Ls2/j;->h1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v5, "ROOT"

    const-string v6, "toLowerCase(...)"

    invoke-static {v3, v5, v1, v3, v6}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v3

    sget-object v7, LD1/c;->g:LD1/c;

    if-eqz v3, :cond_0

    return-object v7

    :cond_0
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const-string v8, "contact_id"

    const-string v9, "display_name"

    const-string v10, "data1"

    const-string v11, "lookup"

    filled-new-array {v8, v9, v10, v11}, [Ljava/lang/String;

    move-result-object v14

    const/4 v15, 0x0

    const/4 v13, 0x1

    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v12

    sget-object v0, Landroid/provider/ContactsContract$CommonDataKinds$Phone;->CONTENT_URI:Landroid/net/Uri;

    const-string v17, "display_name ASC"
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    const/16 v16, 0x0

    const/16 v18, 0x0

    move-object v13, v0

    move v2, v15

    move-object/from16 v15, v16

    move-object/from16 v16, v18

    :try_start_1
    invoke-virtual/range {v12 .. v17}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v12
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    if-eqz v12, :cond_d

    :try_start_2
    invoke-interface {v12, v8}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v0

    invoke-interface {v12, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v8

    invoke-interface {v12, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v9

    invoke-interface {v12, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    move-result v10

    new-instance v11, Ljava/util/LinkedHashSet;

    invoke-direct {v11}, Ljava/util/LinkedHashSet;-><init>()V

    :goto_0
    invoke-interface {v12}, Landroid/database/Cursor;->moveToNext()Z

    move-result v13
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-eqz v13, :cond_c

    const-string v13, ""

    if-ltz v0, :cond_1

    :try_start_3
    invoke-interface {v12, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v14

    if-nez v14, :cond_2

    :cond_1
    move-object v14, v13

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object v2, v0

    const/4 v8, 0x1

    goto/16 :goto_6

    :cond_2
    :goto_1
    if-ltz v8, :cond_3

    invoke-interface {v12, v8}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v15

    if-nez v15, :cond_4

    :cond_3
    move-object v15, v13

    :cond_4
    if-ltz v9, :cond_5

    invoke-interface {v12, v9}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v16

    if-nez v16, :cond_6

    :cond_5
    move-object v2, v13

    goto :goto_2

    :cond_6
    move-object/from16 v2, v16

    :goto_2
    if-ltz v10, :cond_7

    invoke-interface {v12, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v17
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-nez v17, :cond_8

    :cond_7
    move/from16 p1, v0

    move-object v0, v13

    goto :goto_3

    :cond_8
    move/from16 p1, v0

    move-object/from16 v0, v17

    :goto_3
    :try_start_4
    const-string v17, "[^0-9]"

    move/from16 v18, v8

    invoke-static/range {v17 .. v17}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v8

    move/from16 v17, v9

    const-string v9, "compile(...)"

    invoke-static {v9, v8}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v8, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v2

    invoke-virtual {v2, v13}, Ljava/util/regex/Matcher;->replaceAll(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v8, "replaceAll(...)"

    invoke-static {v8, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    const/16 v9, 0xa

    const-string v13, "91"

    if-ne v8, v9, :cond_a

    :try_start_5
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :cond_9
    const/4 v8, 0x1

    goto :goto_5

    :cond_a
    :try_start_6
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v8

    const/16 v9, 0xb

    if-ne v8, v9, :cond_9

    const-string v8, "0"

    const/4 v9, 0x0

    invoke-static {v2, v8, v9}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v8
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    if-eqz v8, :cond_9

    const/4 v8, 0x1

    :try_start_7
    invoke-virtual {v2, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    const-string v9, "substring(...)"

    invoke-static {v9, v2}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_5

    :catchall_1
    move-exception v0

    :goto_4
    move-object v2, v0

    goto :goto_6

    :catchall_2
    move-exception v0

    const/4 v8, 0x1

    goto :goto_4

    :goto_5
    invoke-static {v15}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_b

    invoke-static {v2}, Ls2/j;->Q0(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_b

    invoke-interface {v11, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_b

    invoke-interface {v11, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    new-instance v9, LD1/a;

    invoke-direct {v9, v14, v15, v2, v0}, LD1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :cond_b
    move/from16 v0, p1

    move/from16 v9, v17

    move/from16 v8, v18

    const/4 v2, 0x0

    goto/16 :goto_0

    :cond_c
    const/4 v8, 0x1

    const/4 v0, 0x0

    :try_start_8
    invoke-static {v12, v0}, LS2/a;->l(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    goto :goto_8

    :catch_0
    move-exception v0

    goto :goto_7

    :goto_6
    :try_start_9
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    :catchall_3
    move-exception v0

    move-object v9, v0

    :try_start_a
    invoke-static {v12, v2}, LS2/a;->l(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v9
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_0

    :cond_d
    const/4 v8, 0x1

    goto :goto_8

    :catch_1
    move-exception v0

    const/4 v8, 0x1

    goto :goto_7

    :catch_2
    move-exception v0

    move v8, v13

    :goto_7
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    const-string v9, "Error querying contacts: "

    invoke-static {v9, v2, v4, v0}, Lt/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :goto_8
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_e

    return-object v7

    :cond_e
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_f
    :goto_9
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_10

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v9, v4

    check-cast v9, LD1/a;

    iget-object v9, v9, LD1/a;->b:Ljava/lang/String;

    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v10, v5, v9, v10, v6}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_f

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_10
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ne v2, v8, :cond_11

    new-instance v1, LD1/e;

    invoke-static {v0}, LY1/i;->p0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD1/a;

    invoke-direct {v1, v0}, LD1/e;-><init>(LD1/a;)V

    return-object v1

    :cond_11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-le v2, v8, :cond_12

    new-instance v1, LD1/b;

    invoke-direct {v1, v0}, LD1/b;-><init>(Ljava/util/ArrayList;)V

    return-object v1

    :cond_12
    sget-object v0, LD1/f;->b:Ljava/lang/Object;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_18

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_13
    :goto_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_16

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, LD1/a;

    iget-object v10, v10, LD1/a;->b:Ljava/lang/String;

    sget-object v11, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v11, v5, v10, v11, v6}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v11

    if-eqz v11, :cond_14

    goto :goto_a

    :cond_14
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v11

    :cond_15
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_13

    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    const/4 v13, 0x0

    invoke-static {v10, v12, v13}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v12

    if-eqz v12, :cond_15

    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_16
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ne v0, v8, :cond_17

    new-instance v0, LD1/e;

    invoke-static {v2}, LY1/i;->p0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD1/a;

    invoke-direct {v0, v1}, LD1/e;-><init>(LD1/a;)V

    return-object v0

    :cond_17
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-le v0, v8, :cond_18

    new-instance v0, LD1/b;

    invoke-direct {v0, v2}, LD1/b;-><init>(Ljava/util/ArrayList;)V

    return-object v0

    :cond_18
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_19
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v9, v4

    check-cast v9, LD1/a;

    iget-object v9, v9, LD1/a;->b:Ljava/lang/String;

    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v10, v5, v9, v10, v6}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v10, " "

    const-string v11, "."

    const-string v12, "_"

    const-string v13, "-"

    filled-new-array {v10, v11, v12, v13}, [Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10}, Ls2/j;->b1(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/List;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    move-result v10

    if-eqz v10, :cond_1a

    goto :goto_b

    :cond_1a
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_1b
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_19

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    invoke-static {v10, v1}, Lkotlin/jvm/internal/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_1c

    const/4 v11, 0x0

    invoke-static {v10, v1, v11}, Ls2/r;->D0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v10

    if-eqz v10, :cond_1b

    :cond_1c
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_1d
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ne v2, v8, :cond_1e

    new-instance v1, LD1/e;

    invoke-static {v0}, LY1/i;->p0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD1/a;

    invoke-direct {v1, v0}, LD1/e;-><init>(LD1/a;)V

    return-object v1

    :cond_1e
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-le v2, v8, :cond_1f

    new-instance v1, LD1/b;

    invoke-direct {v1, v0}, LD1/b;-><init>(Ljava/util/ArrayList;)V

    return-object v1

    :cond_1f
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {v3}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2a

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LD1/a;

    iget-object v4, v3, LD1/a;->b:Ljava/lang/String;

    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-static {v9, v5, v4, v9, v6}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v9

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v10

    if-le v9, v10, :cond_20

    move-object v9, v1

    goto :goto_d

    :cond_20
    move-object v9, v4

    :goto_d
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v10

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v11

    if-le v10, v11, :cond_21

    goto :goto_e

    :cond_21
    move-object v4, v1

    :goto_e
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    if-nez v10, :cond_22

    const/high16 v4, 0x3f800000    # 1.0f

    move-object/from16 p1, v1

    move-object/from16 v17, v2

    goto/16 :goto_14

    :cond_22
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    add-int/2addr v10, v8

    new-array v11, v10, [I

    const/4 v15, 0x0

    :goto_f
    if-ge v15, v10, :cond_23

    aput v15, v11, v15

    add-int/lit8 v15, v15, 0x1

    goto :goto_f

    :cond_23
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    add-int/2addr v10, v8

    new-array v12, v10, [I

    const/4 v15, 0x0

    :goto_10
    if-ge v15, v10, :cond_24

    const/4 v13, 0x0

    aput v13, v12, v15

    add-int/lit8 v15, v15, 0x1

    goto :goto_10

    :cond_24
    const/4 v13, 0x0

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v10

    if-gt v8, v10, :cond_28

    move v14, v8

    :goto_11
    move-object/from16 v19, v12

    move-object v12, v11

    move-object/from16 v11, v19

    aput v14, v11, v13

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v15

    if-gt v8, v15, :cond_26

    move v13, v8

    :goto_12
    add-int/lit8 v8, v13, -0x1

    move-object/from16 p1, v1

    invoke-virtual {v9, v8}, Ljava/lang/String;->charAt(I)C

    move-result v1

    move-object/from16 v17, v2

    add-int/lit8 v2, v14, -0x1

    invoke-virtual {v4, v2}, Ljava/lang/String;->charAt(I)C

    move-result v2

    if-ne v1, v2, :cond_25

    const/4 v1, 0x0

    goto :goto_13

    :cond_25
    const/4 v1, 0x1

    :goto_13
    aget v2, v12, v8

    add-int/2addr v2, v1

    aget v1, v12, v13

    const/16 v18, 0x1

    add-int/lit8 v1, v1, 0x1

    aget v8, v11, v8

    add-int/lit8 v8, v8, 0x1

    invoke-static {v1, v8}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    aput v1, v11, v13

    if-eq v13, v15, :cond_27

    add-int/lit8 v13, v13, 0x1

    move-object/from16 v1, p1

    move-object/from16 v2, v17

    const/4 v8, 0x1

    goto :goto_12

    :cond_26
    move-object/from16 p1, v1

    move-object/from16 v17, v2

    :cond_27
    if-eq v14, v10, :cond_29

    add-int/lit8 v14, v14, 0x1

    move-object/from16 v1, p1

    move-object/from16 v2, v17

    const/4 v8, 0x1

    const/4 v13, 0x0

    goto :goto_11

    :cond_28
    move-object/from16 p1, v1

    move-object/from16 v17, v2

    :cond_29
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v1

    aget v1, v11, v1

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v2

    sub-int/2addr v2, v1

    int-to-float v1, v2

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v2

    int-to-float v2, v2

    div-float v4, v1, v2

    :goto_14
    new-instance v1, LX1/d;

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-direct {v1, v3, v2}, LX1/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, p1

    move-object/from16 v2, v17

    const/4 v8, 0x1

    goto/16 :goto_c

    :cond_2a
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2b
    :goto_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LX1/d;

    iget-object v3, v3, LX1/d;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    float-to-double v3, v3

    const-wide v5, 0x3fe6666666666666L    # 0.7

    cmpl-double v3, v3, v5

    if-ltz v3, :cond_2b

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_15

    :cond_2c
    new-instance v0, LB/i;

    const/4 v2, 0x1

    invoke-direct {v0, v2}, LB/i;-><init>(I)V

    invoke-static {v1, v0}, LY1/i;->z0(Ljava/util/ArrayList;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_2d

    goto/16 :goto_18

    :cond_2d
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2e

    new-instance v7, LD1/e;

    invoke-static {v0}, LY1/i;->p0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LX1/d;

    iget-object v0, v0, LX1/d;->b:Ljava/lang/Object;

    check-cast v0, LD1/a;

    invoke-direct {v7, v0}, LD1/e;-><init>(LD1/a;)V

    goto :goto_18

    :cond_2e
    invoke-static {v0}, LY1/i;->p0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LX1/d;

    iget-object v1, v1, LX1/d;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    const/4 v2, 0x1

    invoke-static {v0, v2}, LY1/i;->r0(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LX1/d;

    if-eqz v2, :cond_2f

    iget-object v2, v2, LX1/d;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    goto :goto_16

    :cond_2f
    const/4 v2, 0x0

    :goto_16
    sub-float/2addr v1, v2

    const v2, 0x3e19999a    # 0.15f

    cmpl-float v1, v1, v2

    if-lez v1, :cond_30

    new-instance v7, LD1/e;

    invoke-static {v0}, LY1/i;->p0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LX1/d;

    iget-object v0, v0, LX1/d;->b:Ljava/lang/Object;

    check-cast v0, LD1/a;

    invoke-direct {v7, v0}, LD1/e;-><init>(LD1/a;)V

    goto :goto_18

    :cond_30
    const/4 v1, 0x3

    invoke-static {v0, v1}, LY1/i;->A0(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    invoke-static {v0}, LY1/k;->k0(Ljava/lang/Iterable;)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_31

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LX1/d;

    iget-object v2, v2, LX1/d;->b:Ljava/lang/Object;

    check-cast v2, LD1/a;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_17

    :cond_31
    new-instance v7, LD1/b;

    invoke-direct {v7, v1}, LD1/b;-><init>(Ljava/util/ArrayList;)V

    :goto_18
    return-object v7

    :cond_32
    const-string v0, "Cannot resolve contacts: READ_CONTACTS permission not granted"

    invoke-static {v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, LD1/d;->g:LD1/d;

    return-object v0
.end method
