import React, { useState } from 'react';
import axios from 'axios';
import './App.css';

function App() {
  const [formData, setFormData] = useState({
    functionalRequirement: '',
    leanIX: ''
  });
  const [searchTerm, setSearchTerm] = useState('');
  const [message, setMessage] = useState('');
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [searchResults, setSearchResults] = useState([]);
  const [isSearching, setIsSearching] = useState(false);

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    setFormData(prevState => ({
      ...prevState,
      [name]: value
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setIsSubmitting(true);
    setMessage('');

    try {
      await axios.post('/api/functional-requirements', formData);
      setMessage('Functional requirement submitted successfully!');
      setFormData({
        functionalRequirement: '',
        leanIX: ''
      });
    } catch (error) {
      setMessage('Error submitting functional requirement: ' + error.message);
    } finally {
      setIsSubmitting(false);
    }
  };

  const handleSearch = async (e) => {
    e.preventDefault();
    if (!searchTerm.trim()) {
      setMessage('Please enter a search term');
      return;
    }

    setIsSearching(true);
    setMessage('');

    try {
      const response = await axios.get(`/api/functional-requirements/search?leanIX=${encodeURIComponent(searchTerm)}`);
      setSearchResults(response.data);
      setMessage(`Found ${response.data.length} result(s)`);
    } catch (error) {
      setMessage('Error searching: ' + error.message);
      setSearchResults([]);
    } finally {
      setIsSearching(false);
    }
  };

  return (
    <div className="App">
      <div className="container">
        <h1 className="form-title">ISR Application - Functional Requirements</h1>
        
        {/* Submit Form */}
        <div className="form-container">
          <h2>Submit Functional Requirement</h2>
          <form onSubmit={handleSubmit}>
            <div className="form-group">
              <label htmlFor="functionalRequirement" className="form-label">
                Functional Requirement:
              </label>
              <textarea
                id="functionalRequirement"
                name="functionalRequirement"
                value={formData.functionalRequirement}
                onChange={handleInputChange}
                className="form-input"
                rows="4"
                required
                placeholder="Enter your functional requirement here..."
              />
            </div>
            
            <div className="form-group">
              <label htmlFor="leanIX" className="form-label">
                LeanIX:
              </label>
              <input
                type="text"
                id="leanIX"
                name="leanIX"
                value={formData.leanIX}
                onChange={handleInputChange}
                className="form-input"
                required
                placeholder="Enter LeanIX information..."
              />
            </div>
            
            <button 
              type="submit" 
              className="submit-button"
              disabled={isSubmitting}
            >
              {isSubmitting ? 'Submitting...' : 'Submit'}
            </button>
          </form>
        </div>

        {/* Search Form */}
        <div className="form-container">
          <h2>Search Functional Requirements</h2>
          <form onSubmit={handleSearch}>
            <div className="form-group">
              <label htmlFor="searchTerm" className="form-label">
                Search by LeanIX:
              </label>
              <input
                type="text"
                id="searchTerm"
                name="searchTerm"
                value={searchTerm}
                onChange={(e) => setSearchTerm(e.target.value)}
                className="form-input"
                placeholder="Enter LeanIX to search..."
              />
            </div>
            
            <button 
              type="submit" 
              className="submit-button"
              disabled={isSearching}
            >
              {isSearching ? 'Searching...' : 'Search'}
            </button>
          </form>

          {/* Search Results */}
          {searchResults.length > 0 && (
            <div className="search-results">
              <h3>Search Results:</h3>
              {searchResults.map((result, index) => (
                <div key={result.id || index} className="result-item">
                  <h4>Functional Requirement #{result.id}</h4>
                  <p><strong>Functional Requirement:</strong> {result.functionalRequirement}</p>
                  <p><strong>LeanIX:</strong> {result.leanIX}</p>
                  <p><strong>Created:</strong> {new Date(result.createdAt).toLocaleString()}</p>
                </div>
              ))}
            </div>
          )}
        </div>

        {message && (
          <div className={`message ${message.includes('Error') ? 'error' : 'success'}`}>
            {message}
          </div>
        )}
      </div>
    </div>
  );
}

export default App; 