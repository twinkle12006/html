from wordcloud import WordCloud
import mathplotlib.pyplot as plt

# Sample product reviews
reviews = [
    "This product is amazing!",
    "I love the quality and design.",
    "The price is too high for the features.",
    "Disappointed with the product.",
    "Excellent customer service.",
    "Great value for the money.",
    "The product exceeded my expectations.",
    "Not worth the purchase."
]

# Combine reviews into a single string
text = " ".join(reviews)

# Create and generate the word cloud
wordcloud = WordCloud(width=800, height=400, background_color="white").generate(text)

# Display the word cloud
plt.figure(figsize=(10, 5))
plt.imshow(wordcloud, interpolation="bilinear")
plt.axis("off")
plt.show()
