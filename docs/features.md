### User Authentication

- Sign-Up: Allow users to create an account.
- Log-In: Allow users to log into their account.
- JWT Authentication: Secure endpoints using JWTs for authenticated access.

### Image Management

- Upload Image: Allow users to upload images.
- Transform Image: Allow users to perform various transformations (resize, crop, rotate, watermark etc.).
- Retrieve Image: Allow users to retrieve a saved image in different formats.
- List Images: List all uploaded images by the user with metadata.

### Image Transformation

- Resize
- Crop
- Rotate
- Watermark
- Flip
- Mirror
- Compress
- Change format (JPEG, PNG, etc.)
- Apply filters (grayscale, sepia, etc.)

## Auth Endpoints

#### Sign Up/Register User

```json
POST /register
{
  "username": "user1",
  "password": "password123"
}
Response:
{
    "jwt":"eyJhbGciOiJIUzI1NiIs...",
    "user": {
        "id": 1,
        "username": "user1",
        "email": "user1@example.com",
        "firstName": "John",
        "lastName": "Doe",
        "roles": ["user"]
    }
}
```

#### Login Existing User

```json
POST /login
{
  "username": "user1",
  "password": "password123"
}
Response:
{
    "jwt":"eyJhbGciOiJIUzI1NiIs...",
    "user": {
        "id": 1,
        "username": "user1",
        "email": "user1@example.com",
        "firstName": "John",
        "lastName": "Doe",
        "roles": ["user"]
    }
}
```

## Image Managment Endpoints

#### Upload an image

```
POST /images
Request Body: Multipart form-data with image file
Response: Uploaded image details (URL, metadata).
```

#### Apply transformations to an image

```json
POST /images/:id/transform
{
  "transformations": {
    "resize": {
      "width": "number",
      "height": "number"
    },
    "crop": {
      "width": "number",
      "height": "number",
      "x": "number",
      "y": "number"
    },
    "rotate": "number",
    "format": "string",
    "filters": {
      "grayscale": "boolean",
      "sepia": "boolean"
    }
  }
}
```

#### Retrieve an image

```
GET /images/:id

GET /images?page=1&limit=10
```
