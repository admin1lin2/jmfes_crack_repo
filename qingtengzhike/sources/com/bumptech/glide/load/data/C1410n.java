package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.n */
/* loaded from: classes.dex */
public class C1410n extends AbstractC1408l<InputStream> {

    /* renamed from: h */
    private static final UriMatcher f6302h;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f6302h = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public C1410n(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    /* renamed from: i */
    private InputStream m7767i(Uri uri, ContentResolver contentResolver) {
        int match = f6302h.match(uri);
        if (match != 1) {
            if (match == 3) {
                return m7768j(contentResolver, uri);
            }
            if (match != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        Uri lookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (lookupContact != null) {
            return m7768j(contentResolver, lookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    /* renamed from: j */
    private InputStream m7768j(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC1400d
    /* renamed from: a */
    public Class<InputStream> mo7734a() {
        return InputStream.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC1408l
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo7735c(InputStream inputStream) {
        inputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC1408l
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public InputStream mo7736d(Uri uri, ContentResolver contentResolver) {
        InputStream m7767i = m7767i(uri, contentResolver);
        if (m7767i != null) {
            return m7767i;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }
}
